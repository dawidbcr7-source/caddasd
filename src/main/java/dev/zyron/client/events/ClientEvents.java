package dev.zyron.client.events;
import com.mojang.blaze3d.platform.InputConstants;
import dev.zyron.client.ZyronClient;
import dev.zyron.client.gui.ClickGuiScreen;
import dev.zyron.client.gui.HudEditorScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.glfw.GLFW;
public final class ClientEvents {
 private static KeyMapping openGui,openEditor;
 public static void register(){
 KeyMapping.Category category=KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath("zyron","client"));
 openGui=KeyBindingHelper.registerKeyBinding(new KeyMapping("key.zyron.clickgui",InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,category));
 openEditor=KeyBindingHelper.registerKeyBinding(new KeyMapping("key.zyron.hudeditor",InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_UNKNOWN,category));
 ClientTickEvents.END_CLIENT_TICK.register(ClientEvents::onTick);
 ClientLifecycleEvents.CLIENT_STOPPING.register(client->ZyronClient.get().config().saveActive());
 HudElementRegistry.addLast(ResourceLocation.fromNamespaceAndPath("zyron","hud"),ZyronClient.get().hud()::render);
 }
 private static void onTick(Minecraft mc){
 ZyronClient.get().modules().tickEnabled();
 while(openGui.consumeClick()){if(mc.screen instanceof ClickGuiScreen)mc.setScreen(null);else if(mc.screen==null)mc.setScreen(new ClickGuiScreen());}
 while(openEditor.consumeClick()){if(mc.screen instanceof HudEditorScreen)mc.setScreen(null);else mc.setScreen(new HudEditorScreen());}
 ZyronClient.get().config().tickAutosave();
 }
}
