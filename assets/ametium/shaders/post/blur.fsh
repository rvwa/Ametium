#version 330

layout(std140) uniform BlurConfig {
    vec4 Rects[16];
    vec2 ScreenSize;
    vec2 Direction;
    int Count;
    int Radius;
    int Pad0;
    int Pad1;
};

uniform sampler2D InSampler;

in vec2 texCoord;
out vec4 fragColor;

void main() {
    // Count > 0: solo se escribe dentro de los rectangulos (origen arriba a la izquierda, como shader_solid).
    if (Count > 0) {
        vec2 p = vec2(gl_FragCoord.x, ScreenSize.y - gl_FragCoord.y);
        bool inside = false;
        for (int i = 0; i < Count; i++) {
            vec4 r = Rects[i];
            if (p.x >= r.x && p.x < r.x + r.z && p.y >= r.y && p.y < r.y + r.w) {
                inside = true;
                break;
            }
        }
        if (!inside) discard;
    }

    vec2 texel = Direction / ScreenSize;
    float sigma = max(float(Radius) * 0.5, 0.5);
    vec3 sum = vec3(0.0);
    float total = 0.0;
    for (int i = -Radius; i <= Radius; i++) {
        float weight = exp(-float(i * i) / (2.0 * sigma * sigma));
        sum += texture(InSampler, texCoord + texel * float(i)).rgb * weight;
        total += weight;
    }
    fragColor = vec4(sum / total, 1.0);
}
