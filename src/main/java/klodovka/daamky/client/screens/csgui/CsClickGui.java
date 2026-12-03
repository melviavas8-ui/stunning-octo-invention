package klodovka.daamky.client.screens.csgui;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import klodovka.daamky.client.modules.impl.render.MenuModule;
import klodovka.daamky.client.screens.csgui.CsClickGuiModel.Category;
import klodovka.daamky.client.screens.csgui.CsClickGuiModel.Module;
import klodovka.daamky.utility.misc.KeyCompat;
import klodovka.daamky.utility.render.display.base.CustomDrawContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

/**
 * Lightweight Cs-styled ClickGUI.
 * Top mode strip: Modules / Tools / Scripts / Configs / Interface / Themes
 * Modules mode uses real module categories only (Combat, Movement, ...).
 */
public final class CsClickGui extends Screen {
	private static final int WHITE=0xFFF7F4EC, TEXT=0xFFD9D5C9, MUTED=0xFF898A85;
	private static int ACCENT=0xFFFF8FB9;
	private static final int PANEL=0xF70F0F0F;
	private static int rememberedCategory;
	private static int rememberedMode;

	private static final String[] MODES = {"Modules","Tools","Scripts","Configs","Interface","Themes"};

	private final List<Category> categories;
	private int categoryIndex=rememberedCategory;
	private int modeIndex=rememberedMode;
	private final Set<Module> expandedModules=new HashSet<>();
	private final CsSettingsPanel settings=new CsSettingsPanel();
	private final CsRubberSegment categorySegment=new CsRubberSegment();
	private Module bindingModule;
	private boolean previousDown, previousRightDown, previousEsc;
	private boolean searchFocused, activeFirst, favoritesOnly, compactColumns, closed;
	private static final Set<String> FAVORITES=new HashSet<>();
	private String search="";
	private float scrollOffset,scrollTarget,maxScroll;
	private long lastFrame=System.nanoTime();
	private long lastRenderNanos;

	public CsClickGui(){
		super(Component.literal("Daamky"));
		List<Category> built;
		try { built = CsClickGuiModel.create(); }
		catch (Throwable t) { built = List.of(); }
		this.categories = built;
		if (categoryIndex >= categories.size()) categoryIndex = 0;
		if (modeIndex < 0 || modeIndex >= MODES.length) modeIndex = 0;
	}

	@Override public void extractRenderState(GuiGraphicsExtractor graphics,int mouseX,int mouseY,float tickDelta){
		// Primary native draw path
		drawFrame(graphics, mouseX, mouseY);
	}
	@Override public void extractBackground(GuiGraphicsExtractor graphics,int mouseX,int mouseY,float tickDelta){}

	public boolean isClosed(){return closed;}
	public void markClosed(){closed=true;settings.released();}
	public void ensureSize(int w,int h){if(w>0)width=w;if(h>0)height=h;}

	@Override public void removed(){
		closed=true;settings.released();super.removed();
		if(MenuModule.INSTANCE.isEnabled()) MenuModule.INSTANCE.forceClose();
	}

	/** Called from MenuModule event as a fallback if extract path is skipped. */
	public void renderTop(CustomDrawContext graphics,int mouseX,int mouseY){
		long now = System.nanoTime();
		// avoid double-draw in the same frame
		if (now - lastRenderNanos < 2_000_000L) return;
		lastRenderNanos = now;
		renderBody(graphics, mouseX, mouseY);
	}

	private void drawFrame(GuiGraphicsExtractor graphics, int mouseX, int mouseY){
		try {
			if (width <= 0 || height <= 0) {
				width = Minecraft.getInstance().getWindow().getGuiScaledWidth();
				height = Minecraft.getInstance().getWindow().getGuiScaledHeight();
			}
			CustomDrawContext ctx = CustomDrawContext.of(graphics);
			long now = System.nanoTime();
			if (now - lastRenderNanos < 2_000_000L) return;
			lastRenderNanos = now;
			renderBody(ctx, mouseX, mouseY);
		} catch (Throwable ignored) {}
	}

	private void renderBody(CustomDrawContext graphics,int mouseX,int mouseY){
		long now=System.nanoTime();
		float dt=Math.min(.05f,(now-lastFrame)/1_000_000_000f);
		lastFrame=now;
		boolean down = KeyCompat.isMouseDown(0);
		boolean pressed=down&&!previousDown;
		boolean rightDown = KeyCompat.isMouseDown(1);
		boolean rightPressed=rightDown&&!previousRightDown;
		// Overlay mode: close on ESC edge (screen is null so Screen.keyPressed may not run)
		boolean esc = KeyCompat.isKeyDown(256);
		if (esc && !previousEsc) {
			closed = true;
			settings.released();
			if (MenuModule.INSTANCE.isEnabled()) MenuModule.INSTANCE.forceClose();
			previousDown=down; previousRightDown=rightDown; previousEsc=esc;
			return;
		}
		previousEsc = esc;
		Layout l=Layout.create(width,height);
		boolean popupWasOpen=settings.popupOpen();
		settings.dismissOutside(mouseX,mouseY,pressed);
		boolean basePressed=pressed&&!popupWasOpen,baseDown=down&&!popupWasOpen,baseRightPressed=rightPressed&&!popupWasOpen;
		settings.beginFrame(ACCENT);
		UiDrawList ui=new UiDrawList();

		// dim world
		ui.rect(0,0,width,height,0xB0080810);

		// top MODE strip (above the panel)
		drawModeStrip(ui, l, mouseX, mouseY, basePressed);

		// main panel
		ui.roundedRect(l.x,l.y,l.w,l.h,9*l.s,PANEL)
		  .outlineRoundedRect(l.x,l.y,l.w,l.h,9*l.s,.7f*l.s,0xFF202020)
		  .line(l.x+12*l.s,l.y+52*l.s,l.x+l.w-12*l.s,l.y+52*l.s,.65f*l.s,0xFF242424);

		if (modeIndex == 0) {
			// MODULES mode
			if (categories.isEmpty()) {
				ui.centeredText(l.x+l.w/2, l.y+l.h/2, 10*l.s, MUTED, "No modules", true);
			} else {
				sidebar(ui,l,mouseX,mouseY,baseDown,basePressed,dt);
				Category category=categories.get(Math.min(categoryIndex, categories.size()-1));
				header(ui,l,category,mouseX,mouseY,basePressed);
				moduleGrid(ui,l,category,mouseX,mouseY,baseDown,basePressed,baseRightPressed,dt);
			}
		} else {
			drawSectionPlaceholder(ui, l, MODES[modeIndex]);
		}

		settings.drawPopups(ui,new CsSettingsPanel.Bounds(l.x,l.y,l.w,l.h,l.mainX,l.mainW,l.s),mouseX,mouseY,down,pressed);
		UiRenderer.render(graphics,ui);
		if(!down)settings.released();
		previousDown=down;
		previousRightDown=rightDown;
	}

	private void drawModeStrip(UiDrawList ui, Layout l, int mx, int my, boolean pressed){
		float stripY = l.y - 36*l.s;
		if (stripY < 4) stripY = 4;
		float totalW = 0;
		float pad = 10*l.s, gap = 5*l.s, h = 26*l.s;
		float[] widths = new float[MODES.length];
		for (int i=0;i<MODES.length;i++){
			widths[i] = UiRenderer.textWidth(MODES[i], 8*l.s, true) + pad*2;
			totalW += widths[i] + (i>0?gap:0);
		}
		float x = l.x + (l.w - totalW) * .5f;
		ui.roundedRect(x - 4*l.s, stripY - 3*l.s, totalW + 8*l.s, h + 6*l.s, 8*l.s, 0xE0101014);
		for (int i=0;i<MODES.length;i++){
			boolean on = i == modeIndex;
			boolean over = hit(mx,my,x,stripY,widths[i],h);
			if (pressed && over) {
				modeIndex = i;
				rememberedMode = i;
				scrollOffset = scrollTarget = 0;
				settings.closePopups();
			}
			ui.roundedRect(x, stripY, widths[i], h, 6*l.s, on ? ACCENT : (over ? 0xFF1A1A1A : 0xFF121212));
			ui.centeredText(x + widths[i]*.5f, stripY + h*.5f, 8*l.s, on ? 0xFF1A1218 : TEXT, MODES[i], true);
			x += widths[i] + gap;
		}
	}

	private void drawSectionPlaceholder(UiDrawList ui, Layout l, String name){
		ui.strongText(l.mainX + 16*l.s, l.y + 80*l.s, 14*l.s, WHITE, name);
		ui.text(l.mainX + 16*l.s, l.y + 100*l.s, 8*l.s, MUTED,
			"Section will use the same content as the old menu panel.");
		ui.text(l.mainX + 16*l.s, l.y + 116*l.s, 8*l.s, MUTED,
			"Layout is ready — content port is next.");
	}

	private void sidebar(UiDrawList ui,Layout l,int mx,int my,boolean down,boolean pressed,float dt){
		float cy=l.y+27*l.s;
		float logoX=l.x+14*l.s;
		ui.roundedRect(logoX,l.y+13*l.s,27*l.s,27*l.s,6*l.s,ACCENT)
		  .icon(logoX+13.5f*l.s,cy,15*l.s,0xFF291923,0xE001);

		float right=l.x+l.w-14*l.s;
		float themeX=right-27*l.s;
		float quickX=themeX-88*l.s;
		float availableLeft=logoX+36*l.s;
		float availableRight=quickX-11*l.s;
		float trackWidth=CsRubberSegment.width(categories.size(),l.s);
		float trackX=availableLeft+Math.max(0,availableRight-availableLeft-trackWidth)*.5f;
		float innerX=trackX+2.5f*l.s;
		int next=categorySegment.draw(ui,categories,categoryIndex,innerX,cy,l.s,ACCENT,mx,my,down,pressed,dt);
		if(next!=categoryIndex){
			categoryIndex=next;rememberedCategory=next;settings.released();
			settings.closePopups();scrollOffset=scrollTarget=0;
		}

		if(pressed&&hit(mx,my,themeX,cy-13*l.s,27*l.s,27*l.s))ACCENT=ACCENT==0xFFFF8FB9?0xFFFFBDD4:0xFFFF8FB9;
		ui.roundedRect(themeX,cy-13*l.s,27*l.s,27*l.s,6*l.s,ACCENT)
		  .icon(themeX+13.5f*l.s,cy,11*l.s,0xFF291923,0xE51C);
		for(int i=0;i<3;i++)ui.roundedRect(quickX+i*28*l.s,cy-13*l.s,25*l.s,27*l.s,5*l.s,0xFF171717)
		  .outlineRoundedRect(quickX+i*28*l.s,cy-13*l.s,25*l.s,27*l.s,5*l.s,.5f*l.s,0xFF242424);
		if(pressed&&hit(mx,my,quickX,cy-13*l.s,25*l.s,27*l.s))favoritesOnly=!favoritesOnly;
		if(pressed&&hit(mx,my,quickX+28*l.s,cy-13*l.s,25*l.s,27*l.s))compactColumns=!compactColumns;
		if(pressed&&hit(mx,my,quickX+56*l.s,cy-13*l.s,25*l.s,27*l.s))searchFocused=true;
		ui.icon(quickX+12.5f*l.s,cy,10*l.s,favoritesOnly?ACCENT:MUTED,0xE838)
		  .icon(quickX+40.5f*l.s,cy,10*l.s,compactColumns?ACCENT:MUTED,0xE871)
		  .icon(quickX+68.5f*l.s,cy,10*l.s,searchFocused?ACCENT:MUTED,0xE8B6);
	}

	private void header(UiDrawList ui,Layout l,Category category,int mx,int my,boolean pressed){
		float cy=l.y+79*l.s;
		ui.icon(l.mainX+12*l.s,cy,21*l.s,ACCENT,category.icon());
		ui.strongText(l.mainX+31*l.s,cy-2*l.s,11*l.s,WHITE,category.name());
		long enabled=0;
		for (Module m : category.modules()) if (m.enabled) enabled++;
		float badgeX=l.mainX+31*l.s+Math.min(56,category.name().length()*7+8)*l.s;
		ui.roundedRect(badgeX,cy-10*l.s,42*l.s,13*l.s,4*l.s,0xFF292318)
		  .centeredText(badgeX+21*l.s,cy-3.5f*l.s,7*l.s,ACCENT,enabled+" Active",true);
		ui.roundedRect(badgeX+45*l.s,cy-10*l.s,37*l.s,13*l.s,4*l.s,0xFF242424)
		  .centeredText(badgeX+63.5f*l.s,cy-3.5f*l.s,7*l.s,TEXT,category.modules().size()+" Total",false);

		float searchW=160*l.s,searchX=l.x+l.w-16*l.s-searchW,searchY=l.y+80*l.s;
		if(pressed&&my>l.y+52*l.s)searchFocused=hit(mx,my,searchX,searchY-12*l.s,searchW,24*l.s);
		ui.roundedRect(searchX,searchY-12*l.s,searchW,24*l.s,5*l.s,0xFF181818)
		  .outlineRoundedRect(searchX,searchY-12*l.s,searchW,24*l.s,5*l.s,.6f*l.s,searchFocused?ACCENT:0xFF272727)
		  .icon(searchX+searchW-11*l.s,searchY,10*l.s,MUTED,0xE8B6);
		String shown=search.isEmpty()?"Search...":search;
		if(searchFocused&&(System.currentTimeMillis()/500)%2==0)shown+="_";
		ui.text(searchX+9*l.s,searchY,7.7f*l.s,search.isEmpty()?MUTED:TEXT,shown);
	}

	private void moduleGrid(UiDrawList ui,Layout l,Category category,int mx,int my,
			boolean down,boolean pressed,boolean rightPressed,float dt){
		List<Module> visible=new ArrayList<>();
		String q=search.toLowerCase(Locale.ROOT);
		for(Module m:category.modules()){
			if(favoritesOnly&&!FAVORITES.contains(m.id())) continue;
			if(!q.isEmpty()&&!m.name.toLowerCase(Locale.ROOT).contains(q)) continue;
			visible.add(m);
		}
		if(activeFirst) visible.sort((a,b)->Boolean.compare(b.enabled,a.enabled));

		int columns=compactColumns?2:3;
		float gap=7*l.s,columnW=(l.mainW-gap*(columns-1))/columns;
		scrollOffset+=(scrollTarget-scrollOffset)*Math.min(1,dt*18);
		float viewportTop=l.y+119*l.s,viewportBottom=l.y+l.h-12*l.s;
		float viewportH = viewportBottom - viewportTop;
		float[] ys=new float[columns];
		for(int i=0;i<columns;i++) ys[i]=viewportTop+5*l.s-scrollOffset;
		ui.pushScissor(l.mainX,viewportTop,l.mainW,viewportH);

		float contentBottom = viewportTop;
		for(int i=0;i<visible.size();i++){
			Module m=visible.get(i);int column=i%columns;
			float x=l.mainX+column*(columnW+gap),y=ys[column];
			float baseH=CsCardRenderer.baseHeight(m,l.s);
			float settingsH=expandedModules.contains(m)?CsSettingsPanel.height(m,l.s):0;
			float cardH=baseH+settingsH;

			// CRITICAL PERF: skip cards completely outside the viewport
			boolean inView = y + cardH >= viewportTop - 4 && y <= viewportBottom + 4;
			if (inView) {
				CsClickGuiModel.refresh(m);
				boolean pointerInView=hit(mx,my,l.mainX,viewportTop,l.mainW,viewportH);
				boolean over=pointerInView&&hit(mx,my,x,y,columnW,33*l.s);
				boolean star=pressed&&over&&hit(mx,my,x+7*l.s,y+6*l.s,19*l.s,20*l.s);
				boolean settingsButton=pressed&&over&&hit(mx,my,x+columnW-45*l.s,y+5*l.s,17*l.s,22*l.s);
				boolean bindButton=pressed&&pointerInView&&hit(mx,my,x+columnW-44*l.s,y+42*l.s,34*l.s,17*l.s);
				if(bindButton){bindingModule=m;searchFocused=false;}
				if(star){
					if(!FAVORITES.add(m.id()))FAVORITES.remove(m.id());
				}else if(settingsButton){
					if(!expandedModules.add(m))expandedModules.remove(m);
					settings.closePopups();
				}else if(pressed&&over){
					m.toggle();
				}
				if(rightPressed&&over){
					if(!expandedModules.add(m))expandedModules.remove(m);
					settings.closePopups();
				}
				CsCardRenderer.draw(ui,m,x,y,columnW,cardH,l.s,ACCENT,FAVORITES.contains(m.id()),expandedModules.contains(m),over,
					CsClickGuiModel.keyName(m.keyCode()),bindingModule==m,dt);
				if(expandedModules.contains(m))
					settings.drawSettings(ui,new CsSettingsPanel.Bounds(l.x,l.y,l.w,l.h,l.mainX,l.mainW,l.s),m,x+10*l.s,y+baseH+4*l.s,columnW-20*l.s,
						pointerInView?mx:-100000,pointerInView?my:-100000,down&&pointerInView,pressed&&pointerInView,dt);
			} else {
				// still need layout height
			}
			ys[column]+=cardH+7*l.s;
		}
		contentBottom=ys[0];
		for(int i=1;i<columns;i++) contentBottom=Math.max(contentBottom,ys[i]);
		ui.popScissor();
		maxScroll=Math.max(0,contentBottom+scrollOffset-viewportBottom);
		scrollTarget=Math.max(0,Math.min(maxScroll,scrollTarget));
		if(maxScroll>1){
			float trackH=viewportH-10*l.s, thumbH=Math.max(18*l.s, trackH*(viewportH/(viewportH+maxScroll)));
			float barX=l.x+l.w-8*l.s;
			ui.roundedRect(barX,viewportTop,2.3f*l.s,trackH,1.15f*l.s,0xFF313333);
			ui.roundedRect(barX,viewportTop+(trackH-thumbH)*scrollOffset/Math.max(1,maxScroll),
				2.3f*l.s,thumbH,1.15f*l.s,0xFFB4B7B6);
		}
	}

	private static boolean hit(float mx,float my,float x,float y,float w,float h){
		return mx>=x&&mx<=x+w&&my>=y&&my<=y+h;
	}

	@Override public boolean charTyped(CharacterEvent event){
		if(searchFocused&&event.isAllowedChatCharacter()&&search.length()<28){
			search+=event.codepointAsString();scrollOffset=scrollTarget=0;
			return true;
		}
		return super.charTyped(event);
	}

	@Override public boolean keyPressed(KeyEvent event){
		int glfwKey = KeyCompat.toGlfw(event.key());
		if(bindingModule!=null){
			Module target=bindingModule;
			bindingModule=null;
			if(glfwKey == 256) return true;
			int key = (glfwKey == 259 || glfwKey == 261) ? -1 : glfwKey;
			target.setKeyCode(key);
			return true;
		}
		if(searchFocused){
			if(glfwKey == 259){
				if(!search.isEmpty())search=search.substring(0,search.offsetByCodePoints(search.length(),-1));
				scrollOffset=scrollTarget=0;
				return true;
			}
			if(glfwKey == 257 || glfwKey == 256){searchFocused=false;return true;}
		}
		if(glfwKey == MenuModule.INSTANCE.getKeyCode() || glfwKey == 256){onClose();return true;}
		return super.keyPressed(event);
	}

	@Override public boolean mouseScrolled(double mouseX,double mouseY,double horizontalAmount,double verticalAmount){
		if(bindingModule!=null){
			Module target=bindingModule; bindingModule=null;
			target.setKeyCode(2);
			return true;
		}
		Layout l=Layout.create(width,height);
		if(hit((float)mouseX,(float)mouseY,l.mainX,l.y+119*l.s,l.mainW,l.h-131*l.s)){
			scrollTarget=Math.max(0,Math.min(maxScroll,scrollTarget-(float)verticalAmount*36*l.s));
			settings.closePopups();
			return true;
		}
		return super.mouseScrolled(mouseX,mouseY,horizontalAmount,verticalAmount);
	}

	@Override public boolean mouseClicked(net.minecraft.client.input.MouseButtonEvent click, boolean doubled){
		if(bindingModule!=null){
			Module target=bindingModule; bindingModule=null;
			target.setKeyCode(KeyCompat.mouseToGlfw(click.button()));
			return true;
		}
		return super.mouseClicked(click, doubled);
	}

	@Override public boolean isPauseScreen(){return false;}

	private record Layout(float x,float y,float w,float h,float s,float side,float mainX,float mainW){
		static Layout create(int sw,int sh){
			float designW=900,designH=550,margin=18;
			float fitScale=Math.min((sw-margin*2)/designW,(sh-margin*2)/designH);
			float s=Math.max(.10f,Math.min(.62f,fitScale));
			float w=designW*s,h=designH*s;
			float x=(sw-w)/2,y=(sh-h)/2 + 12*s; // leave room for mode strip above
			float mainX=x+17*s;
			return new Layout(x,y,w,h,s,0,mainX,x+w-mainX-17*s);
		}
	}
}
