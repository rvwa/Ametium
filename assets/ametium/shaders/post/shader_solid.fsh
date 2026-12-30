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
    int Rainbow;
    vec4 RainbowParams;
    float RainbowBrightness;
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

vec3 hsb2rgb(float h, float s, float b) {
    vec3 k = clamp(abs(mod(h * 6.0 + vec3(0.0, 4.0, 2.0), 6.0) - 3.0) - 1.0, 0.0, 1.0);
    return b * mix(vec3(1.0), k, s);
}

vec3 rainbowAt() {
    float y = ScreenSize.y - gl_FragCoord.y;
    float hue = RainbowParams.x - gl_FragCoord.x * RainbowParams.y - y * RainbowParams.z;
    return hsb2rgb(fract(hue), RainbowParams.w, RainbowBrightness);
}

void main() {
    vec4 fill = FillColor;
    vec4 outline = OutlineColor;
    if (Rainbow != 0) {
        vec3 rgb = rainbowAt();
        fill.rgb = rgb;
        outline.rgb = rgb;
    }

    vec4 center = texture(InSampler, texCoord);
    vec2 oneTexel = 1.0 / ScreenSize;

    if (center.a != 0.0) {
        if (fill.a == 0.0) discard;
        if (decorator(Dots, DotsRadius)) {
            center = vec4(fill.rgb, DotsAlpha);
        } else {
            center = fill;
        }
    } else {
        if (Width == 0) discard;

        float dist = float(Width * Width) + 1.0;

        if (FastLines != 0 && Width > 2) {
            bool present = false;
            for (int x = -Width; x <= Width; x += Width) {
                for (int y = -Width; y <= Width; y += Width) {
                    if (texture(InSampler, texCoord + oneTexel * vec2(x, y)).a != 0.0) {
                        present = true;
                        break;
                    }
                }
            }
            if (!present) discard;
        }

        ivec2 coord = ivec2(gl_FragCoord.xy);
        int last = textureSize(PreSampler, 0).y - 1;

        for (int y = -Width; y <= Width; y++) {
            int x = int(texelFetch(PreSampler, ivec2(coord.x, clamp(coord.y + y, 0, last)), 0).r * 255.0 + 0.5);
            if (x <= Width) {
                dist = min(float(x * x + y * y) - 1.0, dist);
            }
        }

        float minDist = float(Width * Width);

        if (dist > minDist) {
            discard;
        } else {
            center.rgb = outline.rgb;
            center.a = min((1.0 - (dist / minDist)) * Glow, 1.0);
            if (dist <= 1.5) center.a = Rainbow != 0 ? 1.0 : 0.8;
            center.a *= outline.a;
        }
    }

    fragColor = center;
}
