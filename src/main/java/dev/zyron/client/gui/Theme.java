package dev.zyron.client.gui;
import dev.zyron.client.ZyronClient;
public final class Theme {
 public static final int BG=0xFF100B1C,BG2=0xFF171126,PANEL=0xFF211633,PANEL_HOVER=0xFF302047,SECONDARY=0xFFA78BFA,HIGHLIGHT=0xFFC4B5FD,TEXT=0xFFF5F3FF,MUTED=0xFF9B8BAC,BORDER=0xFF392650;
 public static int PRIMARY=0xFF8B5CF6;
 public static void applyFromConfig(){try{PRIMARY=ZyronClient.get().config().themePrimary();}catch(Exception ignored){}}
}
