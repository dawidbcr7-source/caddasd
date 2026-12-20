package dev.zyron.client.modules.player;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
public final class SelectedItemDisplayModule extends HudModule {
 public SelectedItemDisplayModule(){super("Selected Item","Name and count of the item currently selected.",Category.PLAYER,0,0xFFA78BFA);}
 private ItemStack held(){return mc.player==null?ItemStack.EMPTY:mc.player.getMainHandItem();}
 private String label(){ItemStack s=held();return s.isEmpty()?"Empty hand":s.getHoverName().getString()+(s.getCount()>1?" x"+s.getCount():"");}
 @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){str(g,label(),0,0,color());}
}
