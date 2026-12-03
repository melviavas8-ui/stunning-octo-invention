package klodovka.daamky.client.screens.csgui;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.font.Font;
import klodovka.daamky.base.font.Fonts;
import klodovka.daamky.base.font.MsdfFont;
import klodovka.daamky.utility.render.display.base.CustomDrawContext;
import klodovka.daamky.utility.render.display.base.ProxyDotRadiusData;

/** Executes a {@link UiDrawList} with the Daamky 2D renderer. */
public final class UiRenderer {
    /** Cs sizes were designed for another font renderer; tune this if text looks too small or big. */
    public static final float TEXT_SCALE = 1.3f;

    private static final Map<Long, Font> FONTS = new HashMap<>();

    private UiRenderer() {}

    private static Font font(boolean strong, float size) {
        MsdfFont face = strong ? Fonts.NEW_SEMIBOLD : Fonts.NEW_MEDIUM;
        int q = Math.max(1, Math.round(size * TEXT_SCALE * 10f));
        long key = ((long) q << 1) | (strong ? 1L : 0L);
        return FONTS.computeIfAbsent(key, k -> new Font(face, q / 10f));
    }

    public static float textWidth(String text, float size, boolean strong) {
        if (text == null || text.isEmpty()) return 0;
        return font(strong, size).width(text);
    }

    private static DaamkyColor col(int argb) {
        return new DaamkyColor(argb);
    }

    private static ProxyDotRadiusData rad(float r) {
        return new ProxyDotRadiusData(r, r, r, r);
    }

    private static int alpha(int c) {
        return c >>> 24;
    }

    public static void render(CustomDrawContext ctx, UiDrawList list) {
        List<UiCommand> commands = list.seal();
        int scissors = 0;
        for (UiCommand command : commands) {
            if (command instanceof UiCommand.Rect c) {
                if (alpha(c.color()) == 0) continue;
                if (c.radius() <= 0.01f) ctx.drawRect(c.x(), c.y(), c.width(), c.height(), col(c.color()));
                else ctx.drawRoundedRect(c.x(), c.y(), c.width(), c.height(), rad(c.radius()), col(c.color()));
            } else if (command instanceof UiCommand.GradientRect c) {
                gradient(ctx, c);
            } else if (command instanceof UiCommand.Outline c) {
                if (alpha(c.color()) == 0) continue;
                ctx.drawRoundedBorder(
                        c.x(), c.y(), c.width(), c.height(), c.thickness(), rad(c.radius()), col(c.color()));
            } else if (command instanceof UiCommand.Circle c) {
                if (alpha(c.color()) == 0) continue;
                float d = c.radius() * 2;
                ctx.drawRoundedRect(c.centerX() - c.radius(), c.centerY() - c.radius(), d, d, rad(c.radius()), col(c.color()));
            } else if (command instanceof UiCommand.Ring c) {
                ring(ctx, c);
            } else if (command instanceof UiCommand.Line c) {
                line(ctx, c.x1(), c.y1(), c.x2(), c.y2(), c.thickness(), c.color());
            } else if (command instanceof UiCommand.Triangle c) {
                triangle(ctx, c);
            } else if (command instanceof UiCommand.PushScissor c) {
                ctx.enableScissor((int) c.x(), (int) c.y(), (int) Math.ceil(c.x() + c.width()), (int) Math.ceil(c.y() + c.height()));
                scissors++;
            } else if (command instanceof UiCommand.PopScissor) {
                if (scissors > 0) {
                    ctx.disableScissor();
                    scissors--;
                }
            } else if (command instanceof UiCommand.Text c) {
                text(ctx, c.x(), c.y(), c.size(), c.color(), c.value(), c.align(), c.strong());
            } else if (command instanceof UiCommand.WheelText c) {
                text(ctx, c.x(), c.y(), c.size(), c.color(), c.value(), c.align(), c.strong());
            } else if (command instanceof UiCommand.Icon c) {
                icon(ctx, c);
            }
            // BackdropBlur and Image are not supported by this bridge yet.
        }
        while (scissors-- > 0) ctx.disableScissor();
    }

    private static void text(
            CustomDrawContext ctx,
            float x,
            float y,
            float size,
            int color,
            String value,
            UiCommand.HorizontalAlign align,
            boolean strong) {
        if (value == null || value.isEmpty() || alpha(color) == 0) return;
        Font f = font(strong, size);
        float w = f.width(value);
        float dx = align == UiCommand.HorizontalAlign.CENTER ? x - w / 2 : align == UiCommand.HorizontalAlign.RIGHT ? x - w : x;
        ctx.drawText(f, value, dx, y - f.height() / 2f, col(color));
    }

    private static void gradient(CustomDrawContext ctx, UiCommand.GradientRect c) {
        int steps = (int) Math.max(2, Math.min(40, (c.horizontal() ? c.width() : c.height()) / 1.5f));
        for (int i = 0; i < steps; i++) {
            float t0 = i / (float) steps, t1 = (i + 1) / (float) steps;
            int color = lerp(c.startColor(), c.endColor(), (t0 + t1) / 2f);
            if (alpha(color) == 0) continue;
            if (c.horizontal()) {
                float x0 = c.x() + c.width() * t0, x1 = c.x() + c.width() * t1;
                strip(ctx, x0, c.y(), x1 - x0 + 0.6f, c.height(), c.radius(), color, i == 0, i == steps - 1, true);
            } else {
                float y0 = c.y() + c.height() * t0, y1 = c.y() + c.height() * t1;
                strip(ctx, c.x(), y0, c.width(), y1 - y0 + 0.6f, c.radius(), color, i == 0, i == steps - 1, false);
            }
        }
    }

    private static void strip(
            CustomDrawContext ctx, float x, float y, float w, float h, float r, int color, boolean first, boolean last, boolean horizontal) {
        if (r > 0.01f && (first || last)) {
            ctx.drawRoundedRect(x, y, w, h, rad(Math.min(r, Math.min(w, h) / 2f)), col(color));
        } else {
            ctx.drawRect(x, y, w, h, col(color));
        }
    }

    private static int lerp(int a, int b, float t) {
        int aa = a >>> 24, ar = a >> 16 & 255, ag = a >> 8 & 255, ab = a & 255;
        int ba = b >>> 24, br = b >> 16 & 255, bg = b >> 8 & 255, bb = b & 255;
        return (Math.round(aa + (ba - aa) * t) << 24)
                | (Math.round(ar + (br - ar) * t) << 16)
                | (Math.round(ag + (bg - ag) * t) << 8)
                | Math.round(ab + (bb - ab) * t);
    }

    private static void line(CustomDrawContext ctx, float x1, float y1, float x2, float y2, float th, int color) {
        if (alpha(color) == 0) return;
        float t = Math.max(0.5f, th);
        if (Math.abs(y1 - y2) < 0.01f) {
            ctx.drawRect(Math.min(x1, x2), y1 - t / 2, Math.abs(x2 - x1), t, col(color));
        } else if (Math.abs(x1 - x2) < 0.01f) {
            ctx.drawRect(x1 - t / 2, Math.min(y1, y2), t, Math.abs(y2 - y1), col(color));
        } else {
            float len = (float) Math.hypot(x2 - x1, y2 - y1);
            int n = Math.max(1, (int) Math.ceil(len / Math.max(0.75f, t * 0.6f)));
            for (int i = 0; i <= n; i++) {
                float p = i / (float) n;
                ctx.drawRect(x1 + (x2 - x1) * p - t / 2, y1 + (y2 - y1) * p - t / 2, t, t, col(color));
            }
        }
    }

    private static void triangle(CustomDrawContext ctx, UiCommand.Triangle c) {
        if (alpha(c.color()) == 0) return;
        float minY = Math.min(c.y1(), Math.min(c.y2(), c.y3())), maxY = Math.max(c.y1(), Math.max(c.y2(), c.y3()));
        for (float y = minY; y < maxY; y += 0.75f) {
            float yy = y + 0.375f;
            float[] xs = new float[3];
            int n = 0;
            n = edge(xs, n, c.x1(), c.y1(), c.x2(), c.y2(), yy);
            n = edge(xs, n, c.x2(), c.y2(), c.x3(), c.y3(), yy);
            n = edge(xs, n, c.x3(), c.y3(), c.x1(), c.y1(), yy);
            if (n >= 2) {
                float a = Math.min(xs[0], xs[1]), b = Math.max(xs[0], xs[1]);
                if (n == 3) {
                    a = Math.min(a, xs[2]);
                    b = Math.max(b, xs[2]);
                }
                ctx.drawRect(a, y, Math.max(0.5f, b - a), 0.75f, col(c.color()));
            }
        }
    }

    private static int edge(float[] xs, int n, float x1, float y1, float x2, float y2, float y) {
        if ((y1 <= y && y < y2) || (y2 <= y && y < y1)) {
            xs[n] = x1 + (y - y1) / (y2 - y1) * (x2 - x1);
            return n + 1;
        }
        return n;
    }

    private static void ring(CustomDrawContext ctx, UiCommand.Ring c) {
        int segs = 48;
        for (int pass = 0; pass < 2; pass++) {
            int color = pass == 0 ? c.trackColor() : c.progressColor();
            if (alpha(color) == 0) continue;
            int count = pass == 0 ? segs : Math.round(segs * Math.max(0, Math.min(1, c.progress())));
            for (int i = 0; i < count; i++) {
                double a = -Math.PI / 2 + 2 * Math.PI * i / segs;
                float x = c.centerX() + (float) Math.cos(a) * c.radius();
                float y = c.centerY() + (float) Math.sin(a) * c.radius();
                ctx.drawRoundedRect(x - c.thickness() / 2, y - c.thickness() / 2, c.thickness(), c.thickness(), rad(c.thickness() / 2), col(color));
            }
        }
    }

    /** Icon codes: Material-style codes are drawn as vectors, plain characters through the Daamky icon font. */
    private static void icon(CustomDrawContext ctx, UiCommand.Icon c) {
        if (alpha(c.color()) == 0) return;
        float x = c.x(), y = c.y(), s = c.size(), t = Math.max(0.6f, s * 0.11f);
        int color = c.color();
        switch (c.codePoint()) {
            case 0xE5CA -> { // check
                line(ctx, x - s * .28f, y + s * .02f, x - s * .08f, y + s * .24f, t, color);
                line(ctx, x - s * .08f, y + s * .24f, x + s * .30f, y - s * .22f, t, color);
            }
            case 0xE5CF -> { // chevron down
                line(ctx, x - s * .26f, y - s * .10f, x, y + s * .16f, t, color);
                line(ctx, x, y + s * .16f, x + s * .26f, y - s * .10f, t, color);
            }
            case 0xE5CE -> { // chevron up
                line(ctx, x - s * .26f, y + s * .10f, x, y - s * .16f, t, color);
                line(ctx, x, y - s * .16f, x + s * .26f, y + s * .10f, t, color);
            }
            case 0xE8B6 -> { // search
                ctx.drawRoundedBorder(x - s * .32f, y - s * .32f, s * .50f, s * .50f, t, rad(s * .25f), col(color));
                line(ctx, x + s * .12f, y + s * .12f, x + s * .34f, y + s * .34f, t, color);
            }
            case 0xE838 -> { // star
                float r = s * .42f, ri = r * .45f;
                for (int i = 0; i < 5; i++) {
                    double a0 = -Math.PI / 2 + i * 2 * Math.PI / 5, a1 = a0 + Math.PI / 5, a2 = a0 + 2 * Math.PI / 5;
                    UiCommand.Triangle tri = new UiCommand.Triangle(
                            x, y,
                            x + (float) Math.cos(a0) * r, y + (float) Math.sin(a0) * r,
                            x + (float) Math.cos(a1) * ri, y + (float) Math.sin(a1) * ri, color);
                    triangle(ctx, tri);
                    triangle(ctx, new UiCommand.Triangle(
                            x, y,
                            x + (float) Math.cos(a1) * ri, y + (float) Math.sin(a1) * ri,
                            x + (float) Math.cos(a2) * r, y + (float) Math.sin(a2) * r, color));
                }
            }
            case 0xE871 -> { // grid
                float g = s * .18f;
                for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++)
                    ctx.drawRoundedRect(x - s * .32f + i * (g + s * .12f), y - s * .32f + j * (g + s * .12f), g * 1.4f, g * 1.4f, rad(s * .05f), col(color));
            }
            case 0xE8B8 -> { // sliders
                line(ctx, x - s * .3f, y - s * .15f, x + s * .3f, y - s * .15f, t, color);
                line(ctx, x - s * .3f, y + s * .15f, x + s * .3f, y + s * .15f, t, color);
                ctx.drawRoundedRect(x - s * .14f, y - s * .24f, s * .18f, s * .18f, rad(s * .09f), col(color));
                ctx.drawRoundedRect(x + s * .06f, y + s * .06f, s * .18f, s * .18f, rad(s * .09f), col(color));
            }
            case 0xE5D2 -> menu(ctx, x, y, s, t, color);
            case 0xE001 -> { // client logo
                Font f = new Font(Fonts.NEW_SEMIBOLD, Math.max(1f, s * 0.95f));
                ctx.drawText(f, "D", x - f.width("D") / 2f, y - f.height() / 2f, col(color));
            }
            case 0xE51C -> { // theme switch
                ctx.drawRoundedBorder(x - s * .3f, y - s * .3f, s * .6f, s * .6f, t, rad(s * .3f), col(color));
                ctx.drawRoundedRect(x - s * .14f, y - s * .14f, s * .28f, s * .28f, rad(s * .14f), col(color));
            }
            default -> {
                int cp = c.codePoint();
                if (cp > 0 && cp < 0x80) { // Daamky icon font character
                    Font f = new Font(Fonts.ICONS, Math.max(1f, s * TEXT_SCALE));
                    String g = String.valueOf((char) cp);
                    ctx.drawText(f, g, x - f.width(g) / 2f, y - f.height() / 2f, col(color));
                } else {
                    ctx.drawRoundedRect(x - s * .3f, y - s * .3f, s * .6f, s * .6f, rad(s * .18f), col(color));
                }
            }
        }
    }

    private static void menu(CustomDrawContext ctx, float x, float y, float s, float t, int color) {
        for (int i = -1; i <= 1; i++) line(ctx, x - s * .3f, y + i * s * .22f, x + s * .3f, y + i * s * .22f, t, color);
    }
}
