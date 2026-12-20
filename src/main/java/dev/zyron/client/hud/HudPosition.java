package dev.zyron.client.hud;
public final class HudPosition {
 public enum Anchor{TOP_LEFT,TOP_CENTER,TOP_RIGHT,MID_LEFT,CENTER,MID_RIGHT,BOTTOM_LEFT,BOTTOM_CENTER,BOTTOM_RIGHT}
 public Anchor anchor=Anchor.TOP_LEFT; public float ox=4,oy=4;
 public HudPosition(){} public HudPosition(Anchor a,float ox,float oy){this.anchor=a;this.ox=ox;this.oy=oy;}
 public float[] origin(int sw,int sh){return switch(anchor){case TOP_LEFT->new float[]{0,0};case TOP_CENTER->new float[]{sw/2f,0};case TOP_RIGHT->new float[]{sw,0};case MID_LEFT->new float[]{0,sh/2f};case CENTER->new float[]{sw/2f,sh/2f};case MID_RIGHT->new float[]{sw,sh/2f};case BOTTOM_LEFT->new float[]{0,sh};case BOTTOM_CENTER->new float[]{sw/2f,sh};case BOTTOM_RIGHT->new float[]{sw,sh};};}
}
