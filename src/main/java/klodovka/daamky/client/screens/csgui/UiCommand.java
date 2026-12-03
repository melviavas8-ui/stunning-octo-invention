package klodovka.daamky.client.screens.csgui;

public sealed interface UiCommand
        permits UiCommand.Rect,
                UiCommand.GradientRect,
                UiCommand.Outline,
                UiCommand.Circle,
                UiCommand.Ring,
                UiCommand.Line,
                UiCommand.Triangle,
                UiCommand.PushScissor,
                UiCommand.PopScissor,
                UiCommand.Text,
                UiCommand.Icon,
                UiCommand.WheelText,
                UiCommand.Image,
                UiCommand.BackdropBlur {
    enum HorizontalAlign {
        LEFT,
        CENTER,
        RIGHT
    }

    record Rect(float x, float y, float width, float height, float radius, int color)
            implements UiCommand {}

    record GradientRect(
            float x,
            float y,
            float width,
            float height,
            float radius,
            int startColor,
            int endColor,
            boolean horizontal)
            implements UiCommand {}

    record Outline(
            float x, float y, float width, float height, float radius, float thickness, int color)
            implements UiCommand {}

    record Circle(float centerX, float centerY, float radius, int color) implements UiCommand {}

    record Ring(
            float centerX,
            float centerY,
            float radius,
            float thickness,
            float progress,
            int trackColor,
            int progressColor)
            implements UiCommand {}

    record Line(float x1, float y1, float x2, float y2, float thickness, int color)
            implements UiCommand {}

    record Triangle(float x1, float y1, float x2, float y2, float x3, float y3, int color)
            implements UiCommand {}

    record PushScissor(float x, float y, float width, float height) implements UiCommand {}

    record PopScissor() implements UiCommand {}

    record BackdropBlur(
            float x,
            float y,
            float width,
            float height,
            float radius,
            float strength,
            float opacity)
            implements UiCommand {}

    /** Borrowed texture: the game owns its lifetime; the UI only owns a NanoVG wrapper. */
    record Image(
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
            int color)
            implements UiCommand {}

    record Text(
            float x,
            float y,
            float size,
            int color,
            String value,
            HorizontalAlign align,
            boolean strong)
            implements UiCommand {}

    record Icon(float x, float y, float size, int color, int codePoint) implements UiCommand {}

    record WheelText(
            float x,
            float y,
            float size,
            int color,
            String value,
            HorizontalAlign align,
            boolean strong,
            float radians,
            float blur)
            implements UiCommand {}
}
