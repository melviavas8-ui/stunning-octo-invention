package klodovka.daamky.client.screens.override.button;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.FaviconTexture;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerData.State;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.network.EventLoopGroupHolder;
import klodovka.daamky.Animation;
import klodovka.daamky.Easing;
import klodovka.daamky.MatrixUtils;
import klodovka.daamky.MinecraftAccess;
import klodovka.daamky.Daamky;
import klodovka.daamky.DaamkyColor;
import klodovka.daamky.base.font.Font;
import klodovka.daamky.base.font.Fonts;
import klodovka.daamky.client.screens.override.server.MenuMultiPlayerScreen;
import klodovka.daamky.utility.misc.Enum3;
import klodovka.daamky.utility.misc.TextUtils;
import klodovka.daamky.utility.misc.ThemeStyle;
import klodovka.daamky.utility.render.RenderShaders;
import klodovka.daamky.utility.render.display.base.MenuDrawContext;
import klodovka.daamky.utility.render.display.base.ProxyDotRadiusData;

public class ServerButton extends ButtonScreen implements MinecraftAccess {
   private final ServerData serverInfo;
   private final FaviconTexture icon;
   private final Animation hoverAnimation = new Animation(250L, Easing.INSTANCE10);
   private final MenuMultiPlayerScreen multiplayerScreen;
   private static final ThreadPoolExecutor PINGER_EXECUTOR = (ThreadPoolExecutor)Executors.newFixedThreadPool(5);
   private byte[] lastFavicon;
   private String pingText = "...";

   public ServerButton(MenuMultiPlayerScreen var1, ServerData var2, float var3, float var4) {
      super(var3, var4);
      this.multiplayerScreen = var1;
      this.serverInfo = var2;
      this.icon = FaviconTexture.forServer(mc.getTextureManager(), var2.ip);
      this.pingServer();
   }

   public void pingServer() {
      this.serverInfo.setState(State.PINGING);
      PINGER_EXECUTOR.submit(() -> {
         try {
            this.multiplayerScreen.getServerListPinger().pingServer(this.serverInfo, () -> {
               this.pingText = this.serverInfo.ping + "ms";
               this.updateFavicon();
            }, () -> {}, EventLoopGroupHolder.remote(false));
         } catch (Exception var2) {
            this.serverInfo.setState(State.UNREACHABLE);
            this.pingText = "Error";
         }
      });
   }

   private void updateFavicon() {
      byte[] var1 = this.serverInfo.getIconBytes();
      if (!Arrays.equals(var1, this.lastFavicon) && var1 != null) {
         try {
            this.icon.upload(NativeImage.read(var1));
            this.lastFavicon = var1;
         } catch (Exception var3) {
         }
      }
   }

   @Override
   public void render(MenuDrawContext var1, float var2, float var3, float var4, float var5) {
      super.render(var1, var2, var3, var4, var5);
      ThemeStyle var6 = ThemeStyle.INSTANCE;
      this.hoverAnimation.method2807(this.bounds.contains(var2, var3));
      var1.drawRoundedRect(
         var4,
         var5,
         this.getWidth(),
         this.getHeight(),
         ProxyDotRadiusData.method8069(6.0F),
         var6.getDaamkyColor12().method7295(var6.getDaamkyColor8(), this.hoverAnimation.getValue())
      );
      var1.drawRoundedBorder(var4, var5, this.getWidth(), this.getHeight(), -0.1F, ProxyDotRadiusData.method8069(4.0F), var6.getDaamkyColor13());
      this.updateFavicon();
      float var7 = 14.0F;
      float var8 = (this.getHeight() - var7) / 2.0F;
      Identifier var9 = this.icon.textureLocation();
      RenderShaders.method5294(
         MatrixUtils.method664(var1.pose()), var9, var4 + var8, var5 + var8, var7, var7, ProxyDotRadiusData.method8069(2.0F), DaamkyColor.INSTANCE
      );
      Font var10 = Fonts.MEDIUM.getFont(8.0F);
      Font var11 = Fonts.MEDIUM.getFont(7.0F);
      float var12 = var4 + var8 + var7 + 6.0F;
      var1.drawText(var10, this.serverInfo.name, var12, var5 + var8 - 1.0F, DaamkyColor.INSTANCE);
      Component var13 = TextUtils.method2105(this.serverInfo.motd != null ? this.serverInfo.motd : Component.nullToEmpty(this.serverInfo.ip));
      var1.enableScissor((int)var12, 0, (int)(var12 + 170.0F), mc.getWindow().getGuiScaledHeight());
      var1.drawText(var11, var13, var12, var5 + var8 + var7 - var11.height(), var6.getDaamkyColor7().method7287());
      var1.disableScissor();
      String var14 = this.serverInfo.status != null ? this.serverInfo.status.getString() : "0/0";
      float var15 = var11.width(this.pingText);
      var1.drawText(var11, this.pingText, var4 + this.getWidth() - var15 - 5.0F, var5 + var8 - 1.0F, var6.getDaamkyColor6());
      var1.drawText(var11, var14, var4 + this.getWidth() - var11.width(var14) - 5.0F, var5 + var8 + 10.0F, var6.getDaamkyColor6());
      RenderShaders.method5277(
         MatrixUtils.method664(var1.pose()),
         var4,
         var5,
         this.getWidth(),
         this.getHeight(),
         0.1F,
         15.0F,
         DaamkyColor.INSTANCE8
            .method7295(Daamky.getInstance().getStyleManager().getCurrentStyle().getPrimaryColor().getDaamkyColor(), this.hoverAnimation.getValue()),
         ProxyDotRadiusData.method8069(4.0F)
      );
   }

   @Override
   public void onClick(double var1, double var3, Enum3 var5) {
      if (var5 == Enum3.LEFT) {
         ServerAddress var6 = ServerAddress.parseString(this.serverInfo.ip);
         ConnectScreen.startConnecting(mc.gui.screen(), mc, var6, this.serverInfo, false, null);
      }
   }

   public void close() {
      this.icon.close();
   }
}
