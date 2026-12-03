#version 330
#extension GL_ARB_separate_shader_objects : require

#include <daamky:common.glsl>

#include <minecraft:dynamictransforms.glsl>
layout(std140) uniform DaamkyData {
    vec2 Size;
    vec4 Radius;
    vec2 Smoothness;
    float Thickness;
    float CornerIndex;
};

layout(location = 0) in vec2 FragCoord; // normalized fragment coord relative to the primitive
layout(location = 1) in vec4 FragColor; // 0 = TL, 1 = TR, 2 = BL, 3 = BR

layout(location = 0) out vec4 OutColor;

void main() {
    vec2 center = Size * 0.5;
    vec2 pixel = FragCoord.xy * Size;


        if (CornerIndex == 0.0) { // Top-Left
            if (pixel.x > center.x || pixel.y > center.y) discard;
        } else if (CornerIndex == 1.0) { // Top-Right
            if (pixel.x < center.x || pixel.y > center.y) discard;
        } else if (CornerIndex == 2.0) { // Bottom-Left
            if (pixel.x > center.x || pixel.y < center.y) discard;
        } else if (CornerIndex == 3.0) { // Bottom-Right
            if (pixel.x < center.x || pixel.y < center.y) discard;
        }
    float distance = roundedBoxSDF(center - (FragCoord * Size), center - 1.0, Radius);

    float alpha = smoothstep(1.0 - Thickness - Smoothness.x - Smoothness.y,
        1.0 - Thickness - Smoothness.y, distance); // internal edge
    alpha *= 1.0 - smoothstep(1.0 - Smoothness.y, 1.0, distance); // external edge

    vec4 finalColor = vec4(FragColor.rgb, FragColor.a * alpha);

    if (finalColor.a == 0.0) { // alpha test
        discard;
    }

    OutColor = finalColor * ColorModulator;
}