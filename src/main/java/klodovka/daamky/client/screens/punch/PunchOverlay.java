package klodovka.daamky.client.screens.punch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import klodovka.daamky.Daamky;
import klodovka.daamky.ModuleCategory;
import klodovka.daamky.base.Module;
import klodovka.daamky.client.modules.impl.render.MenuModule;
import klodovka.daamky.client.settings.BooleanSetting;
import klodovka.daamky.client.settings.ModeSetting;
import klodovka.daamky.client.settings.Setting;
import klodovka.daamky.client.settings.SliderSetting;
import klodovka.daamky.utility.misc.KeyCompat;
import klodovka.daamky.utility.render.display.base.CustomDrawContext;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.font.Font;
import klodovka.daamky.base.font.Fonts;
import klodovka.daamky.utility.render.display.base.ProxyDotRadiusData;

/**
 * Punch-style overlay menu for Daamky (MC 26.3).
 * - No setScreen (Blade-style overlay)
 * - Bottom category dock
 * - Top mode strip: Modules / Tools / Scripts / Configs / Interface / Themes
 * - Module cards with toggle + expand settings
 * Uses Daamky renderer only (no Blade Render2DUtil).
 */
public final class PunchOverlay {
	private static final int BG = 0xE0101014;
	private static final int PANEL = 0xF0151516;
	private static final int CARD = 0xFF1A1A1C;
	private static final int CARD_ON = 0xFF222226;
	private static final int TEXT = 0xFFE8E8EA;
	private static final int MUTED = 0xFF8A8A90;
	private static final int ACCENT = 0xFFFF8FB9;

	private static final String[] MODES = {"Modules", "Tools", "Scripts", "Configs", "Interface", "Themes"};
	private static final ModuleCategory[] CATS = {
		ModuleCategory.COMBAT, ModuleCategory.MOVEMENT, ModuleCategory.PLAYER,
		ModuleCategory.RENDER, ModuleCategory.MISC
	};

	private int modeIndex;
	private int catIndex;
	private final List<Module> visible = new ArrayList<>();
	private Module expanded;
	private Module binding;
	private String search = "";
	private boolean searchFocus;
	private float scroll, scrollTarget, maxScroll;
	private boolean prevLmb, prevRmb, prevEsc;
	private boolean closed;
	private int width, height;
	private long lastNs = System.nanoTime();

	public boolean isClosed() { return closed; }
	public void markClosed() { closed = true; }

	public void ensureSize(int w, int h) {
		if (w > 0) width = w;
		if (h > 0) height = h;
	}

	public void render(CustomDrawContext ctx, int mx, int my) {
		if (closed) return;
		if (width <= 0 || height <= 0) {
			width = 960; height = 540;
		}
		long now = System.nanoTime();
		float dt = Math.min(0.05f, (now - lastNs) / 1_000_000_000f);
		lastNs = now;

		boolean lmb = KeyCompat.isMouseDown(0);
		boolean lPressed = lmb && !prevLmb;
		boolean rmb = KeyCompat.isMouseDown(1);
		boolean esc = KeyCompat.isKeyDown(256);
		if (esc && !prevEsc) {
			closed = true;
			if (MenuModule.INSTANCE.isEnabled()) MenuModule.INSTANCE.forceClose();
			prevLmb = lmb; prevEsc = esc;
			return;
		}
		prevEsc = esc;

		// dim
		fill(ctx, 0, 0, width, height, BG);

		float s = scale();
		float panelW = 900 * s, panelH = 520 * s;
		float px = (width - panelW) / 2f, py = (height - panelH) / 2f + 8 * s;

		// mode strip above panel
		drawModes(ctx, px, py - 34 * s, panelW, 28 * s, mx, my, lPressed, s);

		// panel
		round(ctx, px, py, panelW, panelH, 12 * s, PANEL);

		if (modeIndex == 0) {
			rebuildVisible();
			drawSearch(ctx, px, py, panelW, s, mx, my, lPressed);
			drawCards(ctx, px, py, panelW, panelH, s, mx, my, lPressed, lmb, dt);
			drawCatDock(ctx, px, py, panelW, panelH, s, mx, my, lPressed);
		} else {
			drawPlaceholder(ctx, px, py, panelW, panelH, s, MODES[modeIndex]);
		}

		prevLmb = lmb;
		prevRmb = rmb;
	}

	private float scale() {
		float fit = Math.min((width - 40f) / 900f, (height - 80f) / 560f);
		return Math.max(0.45f, Math.min(0.85f, fit));
	}

	private void drawModes(CustomDrawContext ctx, float x, float y, float w, float h, int mx, int my, boolean pressed, float s) {
		float gap = 5 * s, total = 0;
		float[] widths = new float[MODES.length];
		Font f = font(false, 8 * s);
		for (int i = 0; i < MODES.length; i++) {
			widths[i] = f.width(MODES[i]) + 20 * s;
			total += widths[i] + (i > 0 ? gap : 0);
		}
		float cx = x + (w - total) / 2f;
		round(ctx, cx - 4 * s, y - 3 * s, total + 8 * s, h + 6 * s, 8 * s, 0xE0121214);
		for (int i = 0; i < MODES.length; i++) {
			boolean on = i == modeIndex;
			boolean over = hit(mx, my, cx, y, widths[i], h);
			if (pressed && over) {
				modeIndex = i;
				scroll = scrollTarget = 0;
				expanded = null;
			}
			round(ctx, cx, y, widths[i], h, 6 * s, on ? ACCENT : (over ? 0xFF1C1C1E : 0xFF141416));
			text(ctx, f, MODES[i], cx + widths[i] / 2f, y + h / 2f, on ? 0xFF1A1218 : TEXT, true);
			cx += widths[i] + gap;
		}
	}

	private void drawSearch(CustomDrawContext ctx, float px, float py, float panelW, float s, int mx, int my, boolean pressed) {
		float sw = 200 * s, sh = 22 * s;
		float sx = px + panelW - 16 * s - sw, sy = py + 14 * s;
		if (pressed && hit(mx, my, sx, sy, sw, sh)) searchFocus = true;
		else if (pressed) searchFocus = false;
		round(ctx, sx, sy, sw, sh, 5 * s, 0xFF18181A);
		Font f = font(false, 7.5f * s);
		String shown = search.isEmpty() ? "Search..." : search;
		text(ctx, f, shown, sx + 8 * s, sy + sh / 2f, search.isEmpty() ? MUTED : TEXT, false);
	}

	private void drawPlaceholder(CustomDrawContext ctx, float px, float py, float pw, float ph, float s, String name) {
		Font title = font(true, 14 * s);
		Font body = font(false, 8 * s);
		text(ctx, title, name, px + 24 * s, py + 80 * s, TEXT, false);
		text(ctx, body, "Content from old panels will be wired here.", px + 24 * s, py + 105 * s, MUTED, false);
		text(ctx, body, "Layout matches Punch modes strip.", px + 24 * s, py + 120 * s, MUTED, false);
	}

	private void rebuildVisible() {
		visible.clear();
		if (catIndex < 0 || catIndex >= CATS.length) catIndex = 0;
		ModuleCategory cat = CATS[catIndex];
		String q = search.toLowerCase(Locale.ROOT);
		for (Module m : Daamky.getInstance().getModuleManager().getItems()) {
			if (m.isHidden() || m.getCategory() != cat) continue;
			if (!q.isEmpty() && !m.getName().toLowerCase(Locale.ROOT).contains(q)) continue;
			visible.add(m);
		}
	}

	private void drawCards(CustomDrawContext ctx, float px, float py, float pw, float ph, float s,
			int mx, int my, boolean pressed, boolean down, float dt) {
		float top = py + 48 * s;
		float bottom = py + ph - 70 * s;
		float viewH = bottom - top;
		float cardW = (pw - 48 * s) / 2f - 6 * s;
		float cardH = 52 * s;
		float gap = 10 * s;

		scroll += (scrollTarget - scroll) * Math.min(1f, dt * 16f);

		// rough content height
		int rows = (visible.size() + 1) / 2;
		maxScroll = Math.max(0, rows * (cardH + gap) - viewH + 8 * s);
		scrollTarget = Math.max(0, Math.min(maxScroll, scrollTarget));

		int col = 0;
		float y = top - scroll;
		for (Module m : visible) {
			float x = px + 16 * s + col * (cardW + gap);
			boolean inView = y + cardH >= top - 4 && y <= bottom + 4;
			if (inView) {
				boolean over = hit(mx, my, x, y, cardW, cardH);
				boolean on = m.isEnabled();
				round(ctx, x, y, cardW, cardH, 8 * s, on ? CARD_ON : CARD);
				if (over) outline(ctx, x, y, cardW, cardH, 8 * s, 0.6f * s, ACCENT);

				Font nameF = font(true, 9 * s);
				Font subF = font(false, 6.5f * s);
				text(ctx, nameF, m.getName(), x + 12 * s, y + 18 * s, TEXT, false);
				String desc = m.getDescription();
				if (desc != null && desc.length() > 42) desc = desc.substring(0, 42) + "...";
				text(ctx, subF, desc == null ? "" : desc, x + 12 * s, y + 36 * s, MUTED, false);

				// toggle chip
				float tw = 36 * s, th = 16 * s, tx = x + cardW - tw - 10 * s, ty = y + (cardH - th) / 2f;
				round(ctx, tx, ty, tw, th, th / 2f, on ? ACCENT : 0xFF2A2A2E);
				float knob = th - 4 * s;
				float kx = on ? tx + tw - knob - 2 * s : tx + 2 * s;
				circle(ctx, kx + knob / 2f, ty + th / 2f, knob / 2f, on ? 0xFF151518 : 0xFF9A9AA0);

				if (pressed && over) {
					if (hit(mx, my, tx - 4, ty - 4, tw + 8, th + 8) || true) {
						m.toggle();
					}
				}
				if (pressed && over && KeyCompat.isMouseDown(1)) {
					expanded = expanded == m ? null : m;
				}
			}
			col++;
			if (col >= 2) {
				col = 0;
				y += cardH + gap;
			}
		}

		// settings strip under expanded
		if (expanded != null && expanded.getSettings() != null) {
			float sy = bottom - 8 * s;
			Font f = font(false, 7 * s);
			int n = 0;
			for (Setting set : expanded.getSettings()) {
				if (set == null || !set.isVisible()) continue;
				String line = set.getName();
				if (set instanceof BooleanSetting b) line += "  [" + (b.isEnabled() ? "ON" : "OFF") + "]";
				else if (set instanceof SliderSetting sl) line += "  " + String.format(Locale.ROOT, "%.2f", sl.getValue3());
				else if (set instanceof ModeSetting md) line += "  " + (md.getValue2() != null ? md.getValue2().getName() : "");
				text(ctx, f, line, px + 16 * s, sy - n * 12 * s, MUTED, false);
				n++;
				if (n > 6) break;
			}
		}
	}

	private void drawCatDock(CustomDrawContext ctx, float px, float py, float pw, float ph, float s,
			int mx, int my, boolean pressed) {
		// Punch-style bottom category dock
		int n = CATS.length;
		float btn = 32 * s, gap = 12 * s, pad = 12 * s;
		float dockW = pad * 2 + n * btn + (n - 1) * gap;
		float dockH = 48 * s;
		float dx = px + (pw - dockW) / 2f;
		float dy = py + ph - dockH / 2f - 4 * s;
		round(ctx, dx, dy, dockW, dockH, 12 * s, 0xF018181A);
		Font f = font(false, 6 * s);
		for (int i = 0; i < n; i++) {
			float bx = dx + pad + i * (btn + gap);
			float by = dy + (dockH - btn) / 2f;
			boolean on = i == catIndex;
			boolean over = hit(mx, my, bx, by, btn, btn);
			if (pressed && over) {
				catIndex = i;
				scroll = scrollTarget = 0;
				expanded = null;
			}
			round(ctx, bx, by, btn, btn, 8 * s, on ? ACCENT : (over ? 0xFF2A2A2E : 0xFF1C1C1E));
			String label = CATS[i].getName();
			if (label.length() > 4) label = label.substring(0, 3);
			text(ctx, f, label, bx + btn / 2f, by + btn / 2f, on ? 0xFF1A1218 : TEXT, true);
		}
	}

	// --- draw helpers via Daamky ---
	private static Font font(boolean bold, float size) {
		return new Font(bold ? Fonts.NEW_SEMIBOLD : Fonts.NEW_MEDIUM, Math.max(6f, size));
	}
	private static void fill(CustomDrawContext ctx, float x, float y, float w, float h, int argb) {
		ctx.drawRect(x, y, w, h, new DaamkyColor(argb));
	}
	private static void round(CustomDrawContext ctx, float x, float y, float w, float h, float r, int argb) {
		ctx.drawRoundedRect(x, y, w, h, new ProxyDotRadiusData(r, r, r, r), new DaamkyColor(argb));
	}
	private static void outline(CustomDrawContext ctx, float x, float y, float w, float h, float r, float t, int argb) {
		ctx.drawRoundedBorder(x, y, w, h, t, new ProxyDotRadiusData(r, r, r, r), new DaamkyColor(argb));
	}
	private static void circle(CustomDrawContext ctx, float cx, float cy, float r, int argb) {
		ctx.drawRoundedRect(cx - r, cy - r, r * 2, r * 2, new ProxyDotRadiusData(r, r, r, r), new DaamkyColor(argb));
	}
	private static void text(CustomDrawContext ctx, Font f, String s, float x, float y, int argb, boolean center) {
		if (s == null) s = "";
		float tx = center ? x - f.width(s) / 2f : x;
		float ty = y - f.height() / 2f;
		ctx.drawText(f, s, tx, ty, new DaamkyColor(argb));
	}
	private static boolean hit(float mx, float my, float x, float y, float w, float h) {
		return mx >= x && mx <= x + w && my >= y && my <= y + h;
	}

	/** Scroll from outside (mouse wheel hook). */
	public void onScroll(double amount) {
		scrollTarget = Math.max(0, Math.min(maxScroll, scrollTarget - (float) amount * 28f));
	}

	public void onChar(String ch) {
		if (!searchFocus || ch == null || ch.isEmpty()) return;
		if (search.length() < 24) search += ch;
	}

	public void onBackspace() {
		if (!searchFocus || search.isEmpty()) return;
		search = search.substring(0, search.offsetByCodePoints(search.length(), -1));
	}
}
