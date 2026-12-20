package dev.zyron.client.modules.player;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
public final class InventoryHudModule extends HudModule {
 public InventoryHudModule(){super("Inventory HUD","Renders your 27 storage slots as a compact item grid.",Category.PLAYER,0,0xFFC4B5FD);}
 @Override public float width(){return 9*18;} @Override public float height(){return 3*18;}
 @Override public void draw(GuiGraphics g,float pt){if(mc.player==null)return;for(int i=9;i<36;i++){ItemStack st=mc.player.getInventory().getItem(i);int x=((i-9)%9)*18,y=((i-9)/9)*18;if(!st.isEmpty()){g.renderItem(st,x,y);g.renderItemDecorations(mc.font,st,x,y);}}}
}
