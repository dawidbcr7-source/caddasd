package dev.zyron.client.modules.player;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
public final class EquipmentInfoModule extends HudModule {
 public EquipmentInfoModule(){super("Equipment Info","Main-hand and off-hand item names with durability percent.",Category.PLAYER,0,0xFFA78BFA);}
 private String line(ItemStack s,String tag){if(s.isEmpty())return tag+": empty";String d=s.isDamageableItem()?" "+Math.round(100f*(1f-(float)s.getDamageValue()/s.getMaxDamage()))+"%":"";return tag+": "+s.getHoverName().getString()+d;}
 private String l1(){return line(mc.player==null?ItemStack.EMPTY:mc.player.getMainHandItem(),"Main");}
 private String l2(){return line(mc.player==null?ItemStack.EMPTY:mc.player.getOffhandItem(),"Off");}
 @Override public float width(){return Math.max(text(l1()),text(l2()))+4;} @Override public float height(){return 20;}
 @Override public void draw(GuiGraphics g,float pt){str(g,l1(),0,0,color());str(g,l2(),0,11,color());}
}
