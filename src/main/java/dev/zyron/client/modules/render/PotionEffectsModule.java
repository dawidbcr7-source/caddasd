package dev.zyron.client.modules.render;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.utils.TextUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import java.util.ArrayList;
import java.util.List;
public final class PotionEffectsModule extends HudModule {
 public PotionEffectsModule(){super("Potion Effects","Lists active potion effects with remaining duration.",Category.RENDER,0,0xFFA78BFA);}
 private List<MobEffectInstance> effects(){return mc.player==null?List.of():new ArrayList<>(mc.player.getActiveEffects());}
 private String line(MobEffectInstance e){String name=Component.translatable(e.getEffect().value().getDescriptionId()).getString();return name+" "+(e.getAmplifier()+1)+" "+TextUtil.mmss(e.getDuration());}
 @Override public float width(){int w=40;for(MobEffectInstance e:effects())w=Math.max(w,text(line(e)));return w+4;}
 @Override public float height(){return Math.max(10,effects().size()*11);}
 @Override public void draw(GuiGraphics g,float pt){int y=0;for(MobEffectInstance e:effects()){int c=e.getEffect().value().getColor()|0xFF000000;str(g,line(e),0,y,c);y+=11;}if(effects().isEmpty())str(g,"No effects",0,0,color());}
}
