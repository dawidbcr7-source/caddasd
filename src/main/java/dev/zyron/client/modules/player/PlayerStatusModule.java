package dev.zyron.client.modules.player;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
public final class PlayerStatusModule extends HudModule {
 public PlayerStatusModule(){super("Player Status","Health, absorption, hunger, air and armor value.",Category.PLAYER,0,0xFFC4B5FD);}
 private String l1(){if(mc.player==null)return "HP -";return String.format("HP %.0f/%.0f  Abs %.0f",mc.player.getHealth(),mc.player.getMaxHealth(),mc.player.getAbsorptionAmount());}
 private String l2(){if(mc.player==null)return "Food -";return String.format("Food %d  Air %d  Armor %d",mc.player.getFoodData().getFoodLevel(),mc.player.getAirSupply(),mc.player.getArmorValue());}
 @Override public float width(){return Math.max(text(l1()),text(l2()))+4;} @Override public float height(){return 20;}
 @Override public void draw(GuiGraphics g,float pt){str(g,l1(),0,0,0xFFF87171);str(g,l2(),0,11,color());}
}
