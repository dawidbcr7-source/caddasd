package dev.zyron.client.modules.utility;
import dev.zyron.client.hud.HudModule;
import dev.zyron.client.modules.Category;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;
public final class PingModule extends HudModule {
 public PingModule(){super("Ping Display","Your latency to the current server in milliseconds.",Category.UTILITY,0,0xFFA78BFA);}
 private int ping(){if(mc.player==null||mc.getConnection()==null)return -1;PlayerInfo info=mc.getConnection().getPlayerInfo(mc.player.getUUID());return info==null?-1:info.getLatency();}
 private String label(){int p=ping();return p<0?"Ping -":"Ping "+p+"ms";}
 @Override public float width(){return text(label())+4;} @Override public float height(){return 10;}
 @Override public void draw(GuiGraphics g,float pt){int p=ping();int c=p<0?color():p<80?0xFF34D399:p<160?0xFFFBBF24:0xFFF87171;str(g,label(),0,0,c);}
}
