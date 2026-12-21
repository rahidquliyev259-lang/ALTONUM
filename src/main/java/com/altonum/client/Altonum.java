package com.altonum.client;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.input.Keyboard;

@Mod(modid = Altonum.MODID, name = Altonum.NAME, version = Altonum.VERSION,
     acceptedMinecraftVersions = "[1.12.2]")
public class Altonum {
    public static final String MODID = "altonum";
    public static final String NAME = "ALTONUM";
    public static final String VERSION = "1.0.0";

    private static KeyBinding openMenu;
    private static boolean showFps = true;
    private static boolean showCoords = false;

    @EventHandler
    public void init(FMLInitializationEvent event) {
        openMenu = new KeyBinding("key.altonum.menu", Keyboard.KEY_RSHIFT, "key.categories.altonum");
        ClientRegistry.registerKeyBinding(openMenu);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent event) {
        if (openMenu != null && openMenu.isPressed()) {
            Minecraft mc = Minecraft.getMinecraft();
            if (mc.currentScreen == null) mc.displayGuiScreen(new AltonumMenu());
        }
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.player == null || mc.world == null) return;
        int y = 6;
        if (showFps) {
            mc.fontRenderer.drawStringWithShadow("ALTONUM  |  FPS: " + Minecraft.getDebugFPS(), 6, y, 0xD8D8D8);
            y += 12;
        }
        if (showCoords) {
            String coords = String.format("XYZ: %.1f / %.1f / %.1f",
                mc.player.posX, mc.player.posY, mc.player.posZ);
            mc.fontRenderer.drawStringWithShadow(coords, 6, y, 0xD8D8D8);
        }
    }

    public static boolean isFpsEnabled() { return showFps; }
    public static boolean isCoordsEnabled() { return showCoords; }
    public static void toggleFps() { showFps = !showFps; }
    public static void toggleCoords() { showCoords = !showCoords; }
}
