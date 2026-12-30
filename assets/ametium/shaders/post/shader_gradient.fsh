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
uniform sampler2D PreSampler;

in vec2 texCoord;
out vec4 fragColor;

bool decorator(int dots, int radius) {
    if (dots == 0) return false;
    if (dots == 1) {
        return int(gl_FragCoord.x) - (radius * int(gl_FragCoord.x / float(radius))) == 0
            && int(gl_FragCoord.y) - (radius * int(gl_FragCoord.y / float(radius))) == 0;
    }
    return int(gl_FragCoord.x) % radius == 0 || int(gl_FragCoord.y) % radius == 0;
}

vec4 blending(vec4 base, vec4 blend, float bloomFactor) {
    blend.a *= 1.0 - bloomFactor;
    float outA = blend.a + base.a * (1.0 - blend.a);
    vec3 outRGB = (blend.rgb * blend.a + base.rgb * base.a * (1.0 - blend.a)) / max(outA, 1e-6);
    return vec4(outRGB, outA);
}

float unpack16(vec2 encoded) {
    vec2 bytes = floor(encoded * 255.0 + 0.5);
    return (bytes.x * 256.0 + bytes.y) / 65535.0;
}

float blurFactor(int width, int glowQuality) {
    if (width == 0) return 0.0;

    float blurred = 0.0;
    ivec2 coord = ivec2(gl_FragCoord.xy);
    int last = textureSize(PreSampler, 0).y - 1;

    for (int y = -width; y <= width; y++) {
        blurred += unpack16(texelFetch(PreSampler, ivec2(coord.x, clamp(coord.y + y * glowQuality, 0, last)), 0).rg);
    }

    float norm = float((width * width + width) * 4);
    return clamp(blurred * float(2 * width + 1) / norm, 0.0, 1.0);
}

float wave(float x) {
    return abs(fract(x) * 2.0 - 1.0);
}

vec4 gradient(vec4 rgb1, vec4 rgb2, vec4 rgb3, float stepSize, float time) {
    vec2 frag = gl_FragCoord.xy;
    float d = wave((frag.x + frag.y) / stepSize + time);
    if (Smooth == 0) {
        return mix(rgb1, rgb3, d);
    }
    if (d < 0.5) {
        return mix(rgb1, rgb2, d / 0.5);
    }
    return mix(rgb2, rgb3, (d - 0.5) / 0.5);
}

void main() {
    vec4 center = texture(InSampler, texCoord);
    vec2 oneTexel = 1.0 / ScreenSize;

    vec4 outline = gradient(OutlineColor, OutlineColor2, OutlineColor3, GradientStep * 300.0, Time);

    if (center.a != 0.0) {
        float a = center.a;
        vec4 fill = gradient(FillColor, FillColor2, FillColor3, GradientStep * 300.0, Time);
        if (decorator(Dots, DotsRadius)) {
            center = vec4(fill.rgb, DotsAlpha * step(0.0001, fill.a));
        } else {
            center = fill;
        }
        if (Width != 0 && GlowInner != 0) {
            center = blending(center, vec4(outline.rgb, outline.a * Glow), blurFactor(Width, GlowQuality));
        }
        center.a *= a;
    } else if (Width > 0) {
        float factor = blurFactor(Width, GlowQuality) * Glow;
        if (factor == 0.0) discard;

        if (GlowQuality * Width > 1) {
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    if (x == 0 && y == 0) continue;
                    vec4 tex = texture(InSampler, texCoord + oneTexel * vec2(x, y));
                    if (tex.a > 0.0) {
                        center.rgb = outline.rgb;
                        center.a = tex.a * outline.a;
                        break;
                    }
                }
            }
        }

        if (center.a == 0.0) {
            center = outline;
            center.a *= factor;
        }
    } else {
        discard;
    }

    fragColor = center;
}
