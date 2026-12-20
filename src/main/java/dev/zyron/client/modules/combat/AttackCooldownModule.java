package dev.zyron.client.modules.combat;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiGraphics;
public final class AttackCooldownModule extends HudModule {
 public AttackCooldownModule(){super("Attack Cooldown","Visual bar showing the vanilla attack strength recharge.",Category.COMBAT,0,0xFFA78BFA);}
 @Override public float width(){return 44;} @Override public float height(){return 12;}
 @Override public void draw(GuiGraphics g,float pt){if(mc.player==null)return;float s=mc.player.getAttackStrengthScale(pt);RenderUtil.rect(g,0,2,44,6,0xFF392650);RenderUtil.rect(g,0,2,(int)(44*s),6,s>=1f?0xFF34D399:color());str(g,s>=1f?"READY":"...",0,-8,color());}
}
