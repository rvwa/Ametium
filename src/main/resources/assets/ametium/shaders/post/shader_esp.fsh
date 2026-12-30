#version 330

layout(std140) uniform ShaderConfig {
    vec4 FillColor;
    vec4 FillEndColor;
    vec4 LineColor;
    vec4 LineEndColor;
    vec2 ScreenSize;
    float Phase;
    float Scale;
    float LineWidth;
    float GlowSize;
    float Saturation;
    float Brightness;
    int Mode;
    int Radius;
    int ShowFill;
    int Padding;
};

uniform sampler2D InSampler;
uniform sampler2D PreSampler;

in vec2 texCoord;
out vec4 fragColor;

const float TAU = 6.28318530718;

vec3 hsb2rgb(float h, float s, float b) {
    vec3 k = clamp(abs(mod(h * 6.0 + vec3(0.0, 4.0, 2.0), 6.0) - 3.0) - 1.0, 0.0, 1.0);
    return b * mix(vec3(1.0), k, s);
}

vec4 colorAt(vec4 start, vec4 end) {
    if (Mode == 0) return start;
    float pos = (gl_FragCoord.x + (ScreenSize.y - gl_FragCoord.y) * 0.6) * Scale;
    float t = Phase - pos;
    if (Mode == 1) return mix(start, end, 0.5 - 0.5 * cos(TAU * t));
    return vec4(hsb2rgb(fract(t), Saturation, Brightness), start.a);
}

float edgeDistance() {
    ivec2 coord = ivec2(gl_FragCoord.xy);
    int last = textureSize(PreSampler, 0).y - 1;
    float best = 1e9;
    for (int y = -Radius; y <= Radius; y++) {
        int x = int(texelFetch(PreSampler, ivec2(coord.x, clamp(coord.y + y, 0, last)), 0).r * 255.0 + 0.5);
        if (x <= Radius) best = min(best, float(x * x + y * y));
    }
    return sqrt(best);
}

void main() {
    vec4 mask = texture(InSampler, texCoord);

    if (mask.a != 0.0) {
        if (ShowFill == 0) discard;
        vec4 fill = colorAt(FillColor, FillEndColor);
        fill.a *= mask.a;
        if (fill.a <= 0.0) discard;
        fragColor = fill;
        return;
    }

    if (Radius == 0) discard;
    float d = edgeDistance();
    if (d > float(Radius) + 1.0) discard;

    float edge = d - 0.5;
    float line = LineWidth > 0.0 ? clamp(LineWidth + 0.5 - edge, 0.0, 1.0) : 0.0;
    float glow = 0.0;
    if (GlowSize > 0.0) {
        float g = clamp(1.0 - (edge - LineWidth) / GlowSize, 0.0, 1.0);
        glow = g * g * 0.75;
    }

    float alpha = max(line, glow);
    if (alpha <= 0.0) discard;

    vec4 color = colorAt(LineColor, LineEndColor);
    color.a *= alpha;
    fragColor = color;
}
