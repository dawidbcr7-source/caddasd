package dev.zyron.client.utils;
public final class TextUtil {
 private TextUtil(){}
 public static String cap(String s){return s.isEmpty()?s:Character.toUpperCase(s.charAt(0))+s.substring(1);}
 public static String clock(long ms){long s=ms/1000;return String.format("%02d:%02d:%02d",s/3600,(s%3600)/60,s%60);}
 public static String mmss(int ticks){int s=ticks/20;return String.format("%d:%02d",s/60,s%60);}
}
