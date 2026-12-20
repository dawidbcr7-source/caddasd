package dev.zyron.client.utils;
import net.minecraft.client.gui.GuiGraphics;
public final class RenderUtil {
 private RenderUtil(){}
 public static void rect(GuiGraphics g,int x,int y,int w,int h,int color){g.fill(x,y,x+w,y+h,color);}
 public static void border(GuiGraphics g,int x,int y,int w,int h,int color){g.fill(x,y,x+w,y+1,color);g.fill(x,y+h-1,x+w,y+h,color);g.fill(x,y,x+1,y+h,color);g.fill(x+w-1,y,x+w,y+h,color);}
 public static void gradient(GuiGraphics g,int x,int y,int w,int h,int top,int bottom){g.fillGradient(x,y,x+w,y+h,top,bottom);}
 public static void roundedPanel(GuiGraphics g,int x,int y,int w,int h,int color){g.fill(x+1,y,x+w-1,y+h,color);g.fill(x,y+1,x+1,y+h-1,color);g.fill(x+w-1,y+1,x+w,y+h-1,color);}
}
