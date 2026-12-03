#version 330
#extension GL_ARB_separate_shader_objects : require

#include <daamky:common.glsl>

#include <minecraft:dynamictransforms.glsl>
layout(std140) uniform DaamkyData {
    vec4 Radius;
    float Smoothness;
};

layout(location = 0) in vec2 FragCoord;
layout(location = 1) in vec2 TexCoord;
layout(location = 2) in vec2 FragSize;
layout(location = 3) in vec4 FragColor;

uniform sampler2D Sampler0;

layout(location = 0) out vec4 OutColor;

void main() {
    vec4 texColor = texture(Sampler0, TexCoord);
    float alpha = ralpha(FragSize, FragCoord, Radius, Smoothness);

    vec4 finalColor = texColor * FragColor * ColorModulator;
    finalColor.a *= alpha;

    if (finalColor.a <= 0.0) {
        discard;
    }

    OutColor = finalColor;
}
