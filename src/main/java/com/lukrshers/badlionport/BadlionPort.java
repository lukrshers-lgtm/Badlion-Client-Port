package com.lukrshers.badlionport;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

@Mod(modid = BadlionPort.MODID, name = "Badlion Client Port", version = "0.2.0", clientSideOnly = true)
public class BadlionPort {
    public static final String MODID = "badlionport";
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static final KeyBinding OPEN_MENU =
            new KeyBinding("Open Badlion menu", Keyboard.KEY_RSHIFT, "Badlion Client");

    public static boolean showFps = true;
    public static boolean showCoordinates = true;
    public static boolean showKeystrokes = false;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ClientRegistry.registerKeyBinding(OPEN_MENU);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onGuiOpen(GuiOpenEvent event) {
        if (event.gui instanceof GuiMainMenu) {
            event.gui = new BadlionHomeMenu();
        } else if (event.gui instanceof GuiIngameMenu) {
            event.gui = new BadlionPauseMenu();
        }
    }

    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        while (OPEN_MENU.isPressed()) {
            if (MC.currentScreen == null) {
                MC.displayGuiScreen(new BadlionMenu(null));
            } else if (MC.currentScreen instanceof BadlionMenu) {
                MC.displayGuiScreen(null);
            }
        }
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Text event) {
        if (MC.thePlayer == null || MC.theWorld == null) return;
        int y = 4;
        if (showFps) {
            MC.fontRendererObj.drawString("FPS: " + Minecraft.getDebugFPS(), 4, y, 0xFFFFFF, true);
            y += 10;
        }
        if (showCoordinates) {
            MC.fontRendererObj.drawString(
                    String.format("XYZ: %.1f, %.1f, %.1f", MC.thePlayer.posX, MC.thePlayer.posY, MC.thePlayer.posZ),
                    4, y, 0xFFFFFF, true);
        }
        if (showKeystrokes) {
            int x = 4;
            int top = 36;
            drawKey("W", x + 18, top);
            drawKey("A", x, top + 18);
            drawKey("S", x + 18, top + 18);
            drawKey("D", x + 36, top + 18);
            drawKey("LMB", x, top + 38);
            drawKey("RMB", x + 36, top + 38);
        }
    }

    private void drawKey(String label, int x, int y) {
        net.minecraft.client.gui.Gui.drawRect(x, y, x + 32, y + 16, 0x99000000);
        MC.fontRendererObj.drawString(label, x + 3, y + 4, 0xFFFFFF, true);
    }
}