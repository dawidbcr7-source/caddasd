package dev.zyron.client.utils;
public final class MathUtil {
 private MathUtil(){}
 public static float clamp(float v,float a,float b){return Math.max(a,Math.min(b,v));}
 public static double clamp(double v,double a,double b){return Math.max(a,Math.min(b,v));}
 public static float lerp(float a,float b,float t){return a+(b-a)*t;}
 public static float easeOutCubic(float t){float u=1-clamp(t,0,1);return 1-u*u*u;}
}
