package klodovka.daamky.client.screens.csgui;

/** Smoothed slider value used by the CsClickGui settings rows. */
public final class SliderModel {
    private final float min, max;
    private float value;
    private float shown;

    public SliderModel(float min, float max, float value) {
        this.min = min;
        this.max = Math.max(min + 0.0001f, max);
        this.value = Math.max(this.min, Math.min(this.max, value));
        this.shown = progress();
    }

    private float progress() {
        return (value - min) / (max - min);
    }

    public float value() {
        return value;
    }

    public void set(float v) {
        value = Math.max(min, Math.min(max, v));
    }

    public void setFromMouse(float mouseX, float trackX, float trackW) {
        float p = trackW <= 0 ? 0 : Math.max(0, Math.min(1, (mouseX - trackX) / trackW));
        value = min + (max - min) * p;
    }

    public float update(float dt) {
        float amount = 1.0f - (float) Math.exp(-22.0f * Math.max(0, Math.min(dt, 0.1f)));
        shown += (progress() - shown) * amount;
        return shown;
    }
}
