package dev.zyron.client.modules.combat;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import dev.zyron.client.settings.NumberSetting;
import net.minecraft.client.gui.GuiGraphics;
public final class HitTimingTrainerModule extends HudModule {
 private boolean down=false; private int perfect=0,total=0; private String last="-"; private long lastTime=0; private final NumberSetting threshold;
 public HitTimingTrainerModule(){super("Hit Timing Trainer","Grades your attack timing against the cooldown. No automation.",Category.COMBAT,0,0xFFC4B5FD);threshold=getSettings().num("Perfect At",0.9,0.5,1.0,0.05);}
 @Override public void onFrame(float pt){boolean d=mc.options.keyAttack.isDown();if(d&&!down&&mc.player!=null){float s=mc.player.getAttackStrengthScale(0f);total++;if(s>=threshold.get()){perfect++;last="PERFECT";}else last="EARLY "+Math.round(s*100)+"%";lastTime=System.currentTimeMillis();}down=d;}
 @Override protected void onDisable(){perfect=0;total=0;last="-";}
 private String l1(){return "Timing: "+last;} private String l2(){int acc=total==0?0:Math.round(100f*perfect/total);return "Accuracy "+acc+"% ("+perfect+"/"+total+")";}
 @Override public float width(){return Math.max(text(l1()),text(l2()))+4;} @Override public float height(){return 20;}
 @Override public void draw(GuiGraphics g,float pt){int c=System.currentTimeMillis()-lastTime<600?(last.equals("PERFECT")?0xFF34D399:0xFFFBBF24):color();str(g,l1(),0,0,c);str(g,l2(),0,11,color());}
}
