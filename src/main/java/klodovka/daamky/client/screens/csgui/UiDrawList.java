package klodovka.daamky.client.screens.csgui;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class UiDrawList {
    private final List<UiCommand> commands = new ArrayList<>();
    private int scissorDepth;
    private boolean sealed;
    private boolean backdropQueued;
    private float opacity = 1;

    public float opacity() {
        return opacity;
    }

    /** Affects subsequent commands only. Existing callers retain full opacity. */
    public UiDrawList opacity(float value) {
        checkMutable();
        if (!Float.isFinite(value)) throw new IllegalArgumentException("Opacity must be finite");
        opacity = Math.max(0, Math.min(1, value));
        return this;
    }

    private int tint(int color) {
        return color & 0xFFFFFF | Math.round((color >>> 24) * opacity) << 24;
    }

    public UiDrawList rect(float x, float y, float width, float height, int color) {
        return roundedRect(x, y, width, height, 0, color);
    }

    public UiDrawList roundedRect(
            float x, float y, float width, float height, float radius, int color) {
        checkMutable();
        commands.add(
                new UiCommand.Rect(
                        x,
                        y,
                        positive(width),
                        positive(height),
                        clampRadius(radius, width, height),
                        tint(color)));
        return this;
    }

    public UiDrawList gradientRoundedRect(
            float x,
            float y,
            float width,
            float height,
            float radius,
            int startColor,
            int endColor,
            boolean horizontal) {
        checkMutable();
        commands.add(
                new UiCommand.GradientRect(
                        x,
                        y,
                        positive(width),
                        positive(height),
                        clampRadius(radius, width, height),
                        tint(startColor),
                        tint(endColor),
                        horizontal));
        return this;
    }

    public UiDrawList outlineRoundedRect(
            float x, float y, float width, float height, float radius, float thickness, int color) {
        checkMutable();
        commands.add(
                new UiCommand.Outline(
                        x,
                        y,
                        positive(width),
                        positive(height),
                        clampRadius(radius, width, height),
                        positive(thickness),
                        tint(color)));
        return this;
    }

    public UiDrawList triangle(
            float x1, float y1, float x2, float y2, float x3, float y3, int color) {
        checkMutable();
        commands.add(new UiCommand.Triangle(x1, y1, x2, y2, x3, y3, tint(color)));
        return this;
    }

    public UiDrawList circle(float x, float y, float radius, int color) {
        checkMutable();
        commands.add(new UiCommand.Circle(x, y, positive(radius), tint(color)));
        return this;
    }

    public UiDrawList ring(
            float x,
            float y,
            float radius,
            float thickness,
            float progress,
            int trackColor,
            int progressColor) {
        checkMutable();
        commands.add(
                new UiCommand.Ring(
                        x,
                        y,
                        positive(radius),
                        positive(thickness),
                        Math.max(0, Math.min(1, progress)),
                        tint(trackColor),
                        tint(progressColor)));
        return this;
    }

    public UiDrawList line(float x1, float y1, float x2, float y2, float thickness, int color) {
        checkMutable();
        commands.add(new UiCommand.Line(x1, y1, x2, y2, positive(thickness), tint(color)));
        return this;
    }

    public UiDrawList text(float x, float y, float size, int color, String value) {
        return text(x, y, size, color, value, UiCommand.HorizontalAlign.LEFT, false);
    }

    public UiDrawList strongText(float x, float y, float size, int color, String value) {
        return text(x, y, size, color, value, UiCommand.HorizontalAlign.LEFT, true);
    }

    public UiDrawList centeredText(
            float x, float y, float size, int color, String value, boolean strong) {
        return text(x, y, size, color, value, UiCommand.HorizontalAlign.CENTER, strong);
    }

    public UiDrawList rightText(
            float x, float y, float size, int color, String value, boolean strong) {
        return text(x, y, size, color, value, UiCommand.HorizontalAlign.RIGHT, strong);
    }

    public UiDrawList text(
            float x,
            float y,
            float size,
            int color,
            String value,
            UiCommand.HorizontalAlign align,
            boolean strong) {
        checkMutable();
        if (value != null && !value.isEmpty())
            commands.add(
                    new UiCommand.Text(x, y, positive(size), tint(color), value, align, strong));
        return this;
    }

    public UiDrawList icon(float x, float y, float size, int color, int codePoint) {
        checkMutable();
        commands.add(new UiCommand.Icon(x, y, positive(size), tint(color), codePoint));
        return this;
    }

    public UiDrawList wheelText(
            float x,
            float y,
            float size,
            int color,
            String value,
            UiCommand.HorizontalAlign align,
            boolean strong,
            float radians,
            float blur) {
        checkMutable();
        if (!Float.isFinite(radians) || !Float.isFinite(blur) || blur < 0)
            throw new IllegalArgumentException("Invalid wheel text effect");
        if (value != null && !value.isEmpty())
            commands.add(
                    new UiCommand.WheelText(
                            x,
                            y,
                            positive(size),
                            tint(color),
                            value,
                            align,
                            strong,
                            radians,
                            blur));
        return this;
    }

    public UiDrawList pushScissor(float x, float y, float width, float height) {
        checkMutable();
        commands.add(new UiCommand.PushScissor(x, y, positive(width), positive(height)));
        scissorDepth++;
        return this;
    }

    /** One backdrop region per list; the renderer resolves the world texture during draw. */
    public UiDrawList backdropBlur(
            float x, float y, float width, float height, float radius, float strength) {
        checkMutable();
        if (backdropQueued)
            throw new IllegalStateException("Only one backdrop region is supported per draw list");
        commands.add(
                new UiCommand.BackdropBlur(
                        x,
                        y,
                        positive(width),
                        positive(height),
                        clampRadius(radius, width, height),
                        positive(strength),
                        opacity));
        backdropQueued = true;
        return this;
    }

    public UiDrawList image(
            Object owner,
            int textureId,
            int textureWidth,
            int textureHeight,
            float x,
            float y,
            float width,
            float height,
            float radius,
            float u0,
            float v0,
            float u1,
            float v1,
            boolean nearest,
            int color) {
        checkMutable();
        if (owner == null
                || textureId <= 0
                || textureWidth <= 0
                || textureHeight <= 0
                || !Float.isFinite(u0)
                || !Float.isFinite(v0)
                || !Float.isFinite(u1)
                || !Float.isFinite(v1)
                || u0 < 0
                || v0 < 0
                || u1 > 1
                || v1 > 1
                || u1 <= u0
                || v1 <= v0) throw new IllegalArgumentException("Invalid UI texture");
        commands.add(
                new UiCommand.Image(
                        owner,
                        textureId,
                        textureWidth,
                        textureHeight,
                        x,
                        y,
                        positive(width),
                        positive(height),
                        clampRadius(radius, width, height),
                        u0,
                        v0,
                        u1,
                        v1,
                        nearest,
                        tint(color)));
        return this;
    }

    public UiDrawList popScissor() {
        checkMutable();
        if (scissorDepth == 0) throw new IllegalStateException("No scissor to pop");
        commands.add(new UiCommand.PopScissor());
        scissorDepth--;
        return this;
    }

    public List<UiCommand> seal() {
        if (scissorDepth != 0)
            throw new IllegalStateException("Unbalanced scissor commands: " + scissorDepth);
        sealed = true;
        return Collections.unmodifiableList(commands);
    }

    public boolean isEmpty() {
        return commands.isEmpty();
    }

    private void checkMutable() {
        if (sealed) throw new IllegalStateException("Draw list was already submitted");
    }

    private static float positive(float value) {
        if (!Float.isFinite(value) || value <= 0)
            throw new IllegalArgumentException("Expected a positive finite value");
        return value;
    }

    private static float clampRadius(float radius, float width, float height) {
        if (!Float.isFinite(radius)) throw new IllegalArgumentException("Radius must be finite");
        return Math.max(0, Math.min(radius, Math.min(width, height) * .5f));
    }
}
