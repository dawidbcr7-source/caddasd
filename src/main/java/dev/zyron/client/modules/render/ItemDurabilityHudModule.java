package dev.zyron.client.modules.render;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
public final class ItemDurabilityHudModule extends HudModule {
 public ItemDurabilityHudModule(){super("Item Durability","Durability of the item currently held in your main hand.",Category.RENDER,0,0xFFC4B5FD);}
 private ItemStack held(){return mc.player==null?ItemStack.EMPTY:mc.player.getMainHandItem();}
 private String label(){ItemStack s=held();if(s.isEmpty()||!s.isDamageableItem())return "No tool held";return (s.getMaxDamage()-s.getDamageValue())+" / "+s.getMaxDamage();}
 @Override public float width(){return Math.max(50,text(label()))+4;} @Override public float height(){return 18;}
 @Override public void draw(GuiGraphics g,float pt){ItemStack s=held();str(g,label(),0,0,color());if(!s.isEmpty()&&s.isDamageableItem()){float f=1f-(float)s.getDamageValue()/s.getMaxDamage();RenderUtil.rect(g,0,12,50,4,0xFF392650);RenderUtil.rect(g,0,12,(int)(50*f),4,f>0.5?0xFF34D399:f>0.25?0xFFFBBF24:0xFFF87171);}}
}
