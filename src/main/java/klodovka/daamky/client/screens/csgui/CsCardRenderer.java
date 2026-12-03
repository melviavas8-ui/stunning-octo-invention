package klodovka.daamky.client.screens.csgui;

import klodovka.daamky.client.screens.csgui.CsClickGuiModel.Module;

/** Module card: header with star, name, settings toggle and switch, plus description and bind button. */
final class CsCardRenderer {
    private static final int WHITE = 0xFFF7F4EC, TEXT = 0xFFD9D5C9, MUTED = 0xFF898A85;

    private CsCardRenderer() {}

    static float baseHeight(Module m, float s) {
        return 66 * s;
    }

    static void draw(
            UiDrawList ui,
            Module m,
            float x,
            float y,
            float w,
            float h,
            float s,
            int accent,
            boolean favorite,
            boolean expanded,
            boolean over,
            String keyLabel,
            boolean binding,
            float dt) {
        float p = m.animation.update(dt, 18);
        for (int i = 3; i > 0; i--) ui.roundedRect(x - i * s, y - i * s + 2 * s, w + i * 2 * s, h + i * 2 * s, 8 * s, 0x08000000);
        int base = mix(0xFF131313, mix(0xFF131313, accent, .10f), p);
        ui.roundedRect(x, y, w, h, 6 * s, over ? mix(base, 0xFFFFFFFF, .025f) : base);
        ui.outlineRoundedRect(x, y, w, h, 6 * s, .6f * s, mix(0xFF242424, accent, .45f * p));

        float cy = y + 16.5f * s;
        ui.icon(x + 16.5f * s, cy, 10 * s, favorite ? accent : MUTED, 0xE838);
        ui.strongText(x + 30 * s, cy, 8.6f * s, mix(TEXT, WHITE, p), m.name);

        if (!m.settings.isEmpty()) {
            ui.icon(x + w - 36.5f * s, cy, 9 * s, expanded ? accent : MUTED, expanded ? 0xE5CE : 0xE5CF);
        }
        float tw = 19 * s, th = 10 * s, tx = x + w - tw - 8 * s, ty = cy - th / 2;
        ui.roundedRect(tx, ty, tw, th, th / 2, mix(0xFF2A2A2A, accent, p));
        float knob = th - 3 * s;
        ui.circle(tx + 1.5f * s + knob / 2 + (tw - knob - 3 * s) * p, cy, knob / 2, mix(0xFF8B8B8B, 0xFF151515, p));

        ui.line(x + 10 * s, y + 34 * s, x + w - 10 * s, y + 34 * s, .5f * s, 0xFF232323);
        String d = m.description == null ? "" : m.description;
        float maxW = w - 66 * s;
        if (UiRenderer.textWidth(d, 7f * s, false) > maxW) {
            while (d.length() > 3 && UiRenderer.textWidth(d + "...", 7f * s, false) > maxW) d = d.substring(0, d.length() - 1);
            d = d.trim() + "...";
        }
        ui.text(x + 10 * s, y + 50.5f * s, 7f * s, MUTED, d);

        float bx = x + w - 44 * s, by = y + 42 * s;
        ui.roundedRect(bx, by, 34 * s, 17 * s, 4 * s, binding ? accent : 0xFF202020);
        ui.centeredText(bx + 17 * s, by + 8.5f * s, 6.2f * s, binding ? 0xFF151515 : TEXT, binding ? "..." : keyLabel, true);
    }

    private static int mix(int a, int b, float t) {
        t = Math.max(0, Math.min(1, t));
        int aa = a >>> 24, ar = a >> 16 & 255, ag = a >> 8 & 255, ab = a & 255;
        int ba = b >>> 24, br = b >> 16 & 255, bg = b >> 8 & 255, bb = b & 255;
        return (Math.round(aa + (ba - aa) * t) << 24)
                | (Math.round(ar + (br - ar) * t) << 16)
                | (Math.round(ag + (bg - ag) * t) << 8)
                | Math.round(ab + (bb - ab) * t);
    }
}
