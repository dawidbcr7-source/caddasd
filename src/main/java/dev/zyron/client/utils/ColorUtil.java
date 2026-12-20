package dev.zyron.client.utils;
public final class ColorUtil {
 private ColorUtil(){}
 public static int alpha(int c){return (c>>>24)&0xFF;}
 public static int withAlpha(int c,int a){return (c&0x00FFFFFF)|((a&0xFF)<<24);}
 public static int multiplyAlpha(int c,float f){return withAlpha(c,Math.round(alpha(c)*MathUtil.clamp(f,0,1)));}
 public static int lerp(int a,int b,float t){
 int ar=(a>>16)&255,ag=(a>>8)&255,ab=a&255,aa=(a>>>24)&255;
 int br=(b>>16)&255,bg=(b>>8)&255,bb=b&255,ba=(b>>>24)&255;
 return ((Math.round(MathUtil.lerp(aa,ba,t))&255)<<24)|((Math.round(MathUtil.lerp(ar,br,t))&255)<<16)|((Math.round(MathUtil.lerp(ag,bg,t))&255)<<8)|(Math.round(MathUtil.lerp(ab,bb,t))&255);
 }
}
