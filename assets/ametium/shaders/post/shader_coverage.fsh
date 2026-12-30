#version 330

layout(std140) uniform ShaderConfig {
    vec4 FillColor;
    vec4 FillColor2;
    vec4 FillColor3;
    vec4 OutlineColor;
    vec4 OutlineColor2;
    vec4 OutlineColor3;
    vec2 ScreenSize;
    float Glow;
    float GradientStep;
    float Time;
    float DotsAlpha;
    int Width;
    int FastLines;
    int GlowQuality;
    int GlowInner;
    int Smooth;
    int Dots;
    int DotsRadius;
    int Padding;
};

uniform sampler2D InSampler;

in vec2 texCoord;
out vec4 fragColor;

vec2 pack16(float value) {
    float i = floor(clamp(value, 0.0, 1.0) * 65535.0 + 0.5);
    float hi = floor(i / 256.0);
    return vec2(hi, i - hi * 256.0) / 255.0;
}

void main() {
    ivec2 coord = ivec2(gl_FragCoord.xy);
    int last = textureSize(InSampler, 0).x - 1;
    float sum = 0.0;

    for (int x = -Width; x <= Width; x++) {
        sum += texelFetch(InSampler, ivec2(clamp(coord.x + x * GlowQuality, 0, last), coord.y), 0).a;
    }

    fragColor = vec4(pack16(sum / float(2 * Width + 1)), 0.0, 1.0);
}
