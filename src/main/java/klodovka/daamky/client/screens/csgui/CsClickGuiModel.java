package klodovka.daamky.client.screens.csgui;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import klodovka.daamky.Daamky;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.client.settings.BindSetting;
import klodovka.daamky.client.settings.BooleanSetting;
import klodovka.daamky.client.settings.ButtonSetting;
import klodovka.daamky.client.settings.ColorSetting;
import klodovka.daamky.client.settings.GroupSetting;
import klodovka.daamky.client.settings.ModeSetting;
import klodovka.daamky.client.settings.MultiSelectSetting;
import klodovka.daamky.client.settings.SliderSetting;
import klodovka.daamky.utility.misc.KeyCompat;

/** Adapter between the CsClickGui widgets and the Daamky modules and settings. */
public final class CsClickGuiModel {
    private CsClickGuiModel() {}

    public record Category(String name, int icon, List<Module> modules) {
        public String description() {
            return switch (name) {
                case "Combat" -> "Targeting, combat feedback and defensive tools.";
                case "Movement" -> "Movement, speed and positioning tools.";
                case "Visuals" -> "Materials, effects and visual rendering.";
                case "PvE" -> "Player utilities and world interaction.";
                case "Themes" -> "Colors and themes of the client.";
                default -> "Utilities, world tools and client preferences.";
            };
        }
    }

    public static final class Module {
        public final String name, description;
        public final List<Setting> settings;
        public final AnimatedFloat animation;
        public boolean enabled;
        private final klodovka.daamky.base.Module backing;

        Module(klodovka.daamky.base.Module backing, List<Setting> settings) {
            this.backing = backing;
            this.name = backing.getName();
            String d = backing.getDescription();
            this.description = d == null ? "" : d;
            this.enabled = backing.isEnabled();
            this.settings = List.copyOf(settings);
            this.animation = new AnimatedFloat(enabled ? 1 : 0);
        }

        public String id() {
            return backing.getId();
        }

        public void toggle() {
            backing.toggle();
            refresh();
        }

        public void refresh() {
            enabled = backing.isEnabled();
            animation.setTarget(enabled ? 1 : 0);
        }

        public int keyCode() {
            return backing.getKeyCode();
        }

        public void setKeyCode(int key) {
            backing.setKeyCode(key);
        }
    }

    public sealed interface Setting permits Toggle, Slider, Choice, Group, ColorValue, Key, Action {
        String name();

        String hint();

        default boolean visible() {
            return true;
        }
    }

    public static final class Toggle implements Setting {
        private final String name, hint;
        private final BooleanSupplier getter, visibility;
        private final Consumer<Boolean> setter;
        public final AnimatedFloat animation;
        public boolean value;

        Toggle(String name, String hint, BooleanSupplier getter, Consumer<Boolean> setter, BooleanSupplier visibility) {
            this.name = name;
            this.hint = hint == null ? "" : hint;
            this.getter = getter;
            this.setter = setter;
            this.visibility = visibility;
            this.value = getter.getAsBoolean();
            this.animation = new AnimatedFloat(value ? 1 : 0);
        }

        public String name() {
            return name;
        }

        public String hint() {
            return hint;
        }

        public boolean visible() {
            return visibility.getAsBoolean();
        }

        public void refresh() {
            value = getter.getAsBoolean();
            animation.setTarget(value ? 1 : 0);
        }

        public void toggle() {
            setter.accept(!getter.getAsBoolean());
            refresh();
        }
    }

    public static final class Slider implements Setting {
        private final SliderSetting backing;
        private final String suffix;
        public final SliderModel model;

        Slider(SliderSetting backing) {
            this.backing = backing;
            String s = backing.getSuffix();
            this.suffix = s == null || s.isBlank() ? "" : (s.startsWith(" ") ? s : " " + s).replace(" %", "%");
            this.model = new SliderModel(backing.getMin(), backing.getMax(), backing.getValue3());
        }

        public String name() {
            return backing.getName();
        }

        public String hint() {
            return backing.getDescription();
        }

        public boolean visible() {
            return backing.isVisible();
        }

        public String value() {
            float value = model.value();
            String formatted = Math.abs(value - Math.round(value)) < .01f
                    ? Integer.toString(Math.round(value))
                    : String.format(java.util.Locale.ROOT, "%.2f", value);
            return formatted + suffix;
        }

        public void refresh() {
            if (Math.abs(backing.getValue3() - model.value()) > 0.0001f) model.set(backing.getValue3());
        }

        public void sync() {
            float step = backing.getFloatValue2();
            float v = model.value();
            if (step > 0) {
                v = backing.getMin() + Math.round((v - backing.getMin()) / step) * step;
                v = Math.max(backing.getMin(), Math.min(backing.getMax(), v));
            }
            if (Math.abs(v - backing.getValue3()) > 0.00001f) backing.method2400(v);
        }
    }

    public static final class Choice implements Setting {
        private final ModeSetting backing;
        public final List<String> values;
        public int selected;

        Choice(ModeSetting backing) {
            this.backing = backing;
            this.values = backing.getValues().stream().map(ModeSetting.Entry::getName).toList();
            this.selected = Math.max(0, backing.getIndex());
        }

        public String name() {
            return backing.getName();
        }

        public String hint() {
            return backing.getDescription();
        }

        public boolean visible() {
            return backing.isVisible();
        }

        public String value() {
            return values.isEmpty() ? "" : values.get(Math.min(selected, values.size() - 1));
        }

        public void refresh() {
            selected = Math.max(0, backing.getIndex());
        }

        public void select(int index) {
            if (values.isEmpty()) return;
            selected = Math.max(0, Math.min(values.size() - 1, index));
            backing.setValue(backing.getValues().get(selected));
        }
    }

    public static final class Group implements Setting {
        private final MultiSelectSetting backing;
        public final List<Toggle> values;

        Group(MultiSelectSetting backing) {
            this.backing = backing;
            List<Toggle> list = new ArrayList<>();
            for (MultiSelectSetting.Entry e : backing.getItems2()) {
                list.add(new Toggle(e.getName(), "", () -> e.isEnabled(), v -> e.setEnabled(v), () -> true));
            }
            this.values = List.copyOf(list);
        }

        public String name() {
            return backing.getName();
        }

        public String hint() {
            return backing.getDescription();
        }

        public boolean visible() {
            return backing.isVisible();
        }

        public void refresh() {
            for (Toggle t : values) t.refresh();
        }

        public String summary() {
            long enabled = values.stream().filter(v -> v.value).count();
            return enabled + "/" + values.size() + " enabled";
        }
    }

    public static final class ColorValue implements Setting {
        private final ColorSetting backing;
        private float h, s, b, a;

        ColorValue(ColorSetting backing) {
            this.backing = backing;
            load(backing.method1445());
        }

        private void load(int argb) {
            float[] hsb = java.awt.Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null);
            h = hsb[0];
            s = hsb[1];
            b = hsb[2];
            a = (argb >>> 24) / 255f;
        }

        private void push() {
            int rgb = java.awt.Color.HSBtoRGB(h, s, b) & 0xFFFFFF;
            int argb = (Math.round(a * 255) << 24) | rgb;
            backing.setDaamkyColor(new DaamkyColor(argb));
        }

        public String name() {
            return backing.getName();
        }

        public String hint() {
            return backing.getDescription();
        }

        public boolean visible() {
            return backing.isVisible();
        }

        public int argb() {
            return backing.method1445();
        }

        public String value() {
            return String.format("#%06X", argb() & 0xFFFFFF);
        }

        public float hue() {
            return h;
        }

        public float saturation() {
            return s;
        }

        public float brightness() {
            return b;
        }

        public float alpha() {
            return a;
        }

        public void setHsb(float hue, float saturation, float brightness) {
            h = hue;
            s = saturation;
            b = brightness;
            push();
        }

        public void setAlpha(float alpha) {
            a = alpha;
            push();
        }
    }

    public record Key(String name, String hint, String key) implements Setting {}

    public static final class Action implements Setting {
        private final ButtonSetting backing;

        Action(ButtonSetting backing) {
            this.backing = backing;
        }

        public String name() {
            return backing.getName();
        }

        public String hint() {
            return backing.getDescription();
        }

        public boolean visible() {
            return backing.isVisible();
        }

        public void run() {
            Runnable r = backing.getRunnable();
            if (r != null) r.run();
        }
    }

    public static String keyName(int key) {
        // Mouse buttons are stored as 0..4 (KeyName.MOUSE_*)
        if (key == 0) return "MOUSE1";
        if (key == 1) return "MOUSE2";
        if (key == 2) return "MOUSE3";
        if (key == 3) return "MOUSE4";
        if (key == 4) return "MOUSE5";
        if (key < 0) return "NONE";
        String n = KeyCompat.keyName(key);
        if (n != null && !n.isBlank()) return n.toUpperCase(java.util.Locale.ROOT);
        return switch (key) {
            case 32 -> "SPACE";
            case 340 -> "LSHIFT";
            case 344 -> "RSHIFT";
            case 341 -> "LCTRL";
            case 345 -> "RCTRL";
            case 342 -> "LALT";
            case 346 -> "RALT";
            case 258 -> "TAB";
            case 257 -> "ENTER";
            case 280 -> "CAPS";
            default -> key >= 290 && key <= 314 ? "F" + (key - 290 + 1) : "KEY" + key;
        };
    }

    private static String catName(ModuleCategory category) {
        String key = "category." + category.name().toLowerCase(java.util.Locale.ROOT);
        String tr = Daamky.getInstance().getLocalization().translate(key);
        if (tr != null && !tr.equals(key) && !tr.isBlank()) return tr;
        String lang = Daamky.getInstance().getLocalization().getText();
        if ("ru".equals(lang)) {
            return switch (category) {
                case COMBAT -> "Бой";
                case MOVEMENT -> "Движение";
                case MISC -> "Разное";
                case RENDER -> "Визуалы";
                case PLAYER -> "Игрок";
                case THEMES -> "Темы";
            };
        }
        return category.getName();
    }

    public static List<Category> create() {
        List<Category> result = new ArrayList<>();
        for (ModuleCategory category : ModuleCategory.values()) {
            List<Module> modules = new ArrayList<>();
            for (klodovka.daamky.base.Module core : Daamky.getInstance().getModuleManager().getItems()) {
                if (core.getCategory() != category || core.isHidden()) continue;
                modules.add(live(core));
            }
            if (modules.isEmpty()) continue;
            String icon = category.getIcon();
            result.add(new Category(catName(category), icon == null || icon.isEmpty() ? '?' : icon.charAt(0), modules));
        }
        // Extra tabs from the old menu
        addExtra(result, "Tools", '7', m -> {
            String n = m.getNameLower();
            return n.contains("tool") || n.contains("helper") || n.contains("inventory")
                || n.contains("craft") || n.contains("auction");
        });
        addExtra(result, "HUD", ':', m -> {
            String n = m.getNameLower();
            return n.contains("hud") || n.contains("interface") || n.contains("watermark")
                || n.contains("arraylist") || n.contains("targethud") || n.contains("crosshair");
        });
        addExtra(result, "Scripts", ';', m -> {
            String n = m.getNameLower();
            return n.contains("script") || n.contains("lua");
        });
        addExtra(result, "Configs", 'C', m -> {
            String n = m.getNameLower();
            return n.contains("config") || n.contains("profile") || n.contains("theme");
        });
        return result;
    }

    private static void addExtra(List<Category> result, String name, int icon,
            java.util.function.Predicate<klodovka.daamky.base.Module> filter) {
        List<Module> modules = new ArrayList<>();
        for (klodovka.daamky.base.Module core : Daamky.getInstance().getModuleManager().getItems()) {
            if (core.isHidden()) continue;
            if (filter.test(core)) modules.add(live(core));
        }
        String label = name;
        String lang = Daamky.getInstance().getLocalization().getText();
        if ("ru".equals(lang)) {
            label = switch (name) {
                case "Tools" -> "Инструменты";
                case "HUD" -> "Интерфейс";
                case "Scripts" -> "Скрипты";
                case "Configs" -> "Конфиги";
                default -> name;
            };
        }
        result.add(new Category(label, icon, modules));
    }

    private static Module live(klodovka.daamky.base.Module core) {
        List<Setting> settings = new ArrayList<>();
        List<klodovka.daamky.client.settings.Setting> source = core.getSettings();
        if (source != null) collect(source, settings);
        return new Module(core, settings);
    }

    private static void collect(List<klodovka.daamky.client.settings.Setting> source, List<Setting> out) {
        for (klodovka.daamky.client.settings.Setting setting : source) {
            if (setting instanceof BooleanSetting v) {
                out.add(new Toggle(v.getName(), v.getDescription(), v::isEnabled, v::setEnabled, v::isVisible));
            } else if (setting instanceof SliderSetting v) {
                out.add(new Slider(v));
            } else if (setting instanceof ModeSetting v) {
                if (!v.getValues().isEmpty()) out.add(new Choice(v));
            } else if (setting instanceof MultiSelectSetting v) {
                if (!v.getItems2().isEmpty()) out.add(new Group(v));
            } else if (setting instanceof ColorSetting v) {
                out.add(new ColorValue(v));
            } else if (setting instanceof ButtonSetting v) {
                out.add(new Action(v));
            } else if (setting instanceof BindSetting v) {
                out.add(new Key(v.getName(), v.getDescription(), keyName(v.getKeyCode())));
            } else if (setting instanceof GroupSetting v) {
                collect(v.getSettings(), out);
            }
        }
    }

    /** Re-reads live values from the backing settings so changes made elsewhere show up. */
    public static void refresh(Module module) {
        module.refresh();
        for (Setting s : module.settings) {
            if (s instanceof Toggle t) t.refresh();
            else if (s instanceof Slider t) t.refresh();
            else if (s instanceof Choice t) t.refresh();
            else if (s instanceof Group t) t.refresh();
        }
    }
}
