package dev.zyron.client.modules.render;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
public final class ArmorHudModule extends HudModule {
 private static final EquipmentSlot[] SLOTS={EquipmentSlot.HEAD,EquipmentSlot.CHEST,EquipmentSlot.LEGS,EquipmentSlot.FEET};
 public ArmorHudModule(){super("Armor HUD","Shows equipped armor pieces with durability bars.",Category.RENDER,0,0xFFA78BFA);}
 @Override public float width(){return 34;} @Override public float height(){return 4*18;}
 @Override public void draw(GuiGraphics g,float pt){if(mc.player==null)return;int y=0;for(EquipmentSlot slot:SLOTS){ItemStack st=mc.player.getItemBySlot(slot);if(!st.isEmpty()){g.renderItem(st,0,y);if(st.isDamageableItem()){float f=1f-(float)st.getDamageValue()/st.getMaxDamage();RenderUtil.rect(g,18,y+6,14,3,0xFF392650);RenderUtil.rect(g,18,y+6,(int)(14*f),3,f>0.5?0xFF34D399:f>0.25?0xFFFBBF24:0xFFF87171);}}y+=18;}}
}
