package dev.zyron.client.modules.utility;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
public final class KeystrokesModule extends HudModule {
 public KeystrokesModule(){super("Keystrokes","Visual WASD, jump and mouse button state display.",Category.UTILITY,0,0xFFC4B5FD);}
 @Override public float width(){return 56;} @Override public float height(){return 56;}
 private void key(GuiGraphics g,int x,int y,int w,int h,String label,boolean down){RenderUtil.roundedPanel(g,x,y,w,h,down?0xFF8B5CF6:0xC0211633);RenderUtil.border(g,x,y,w,h,0xFF392650);g.drawString(mc.font,label,x+(w-mc.font.width(label))/2,y+(h-8)/2,down?0xFF100B1C:0xFFF5F3FF,false);}
 @Override public void draw(GuiGraphics g,float pt){key(g,19,0,18,18,"W",mc.options.keyUp.isDown());key(g,0,19,18,18,"A",mc.options.keyLeft.isDown());key(g,19,19,18,18,"S",mc.options.keyDown.isDown());key(g,38,19,18,18,"D",mc.options.keyRight.isDown());key(g,0,38,27,16,"LMB",mc.options.keyAttack.isDown());key(g,29,38,27,16,"RMB",mc.options.keyUse.isDown());}
}
