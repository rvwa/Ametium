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

in vec2 texCoord;
out vec4 fragColor;

void main() {
    ivec2 coord = ivec2(gl_FragCoord.xy);
    int last = textureSize(InSampler, 0).x - 1;
    int nearest = 255;

    for (int x = 0; x <= Radius; x++) {
        if (texelFetch(InSampler, ivec2(clamp(coord.x - x, 0, last), coord.y), 0).a != 0.0
                || texelFetch(InSampler, ivec2(clamp(coord.x + x, 0, last), coord.y), 0).a != 0.0) {
            nearest = x;
            break;
        }
    }

    fragColor = vec4(float(nearest) / 255.0, 0.0, 0.0, 1.0);
}
