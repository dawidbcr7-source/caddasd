package dev.zyron.client.modules;
public enum Category {
 COMBAT("Combat"),MOVEMENT("Movement"),RENDER("Render"),PLAYER("Player"),UTILITY("Utility");
 private final String display; Category(String d){this.display=d;} public String display(){return display;}
}
