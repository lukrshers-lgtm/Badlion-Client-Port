package com.lukrshers.badlionport;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;

/**
 * Forge-side adaptation of the repository's ShowFPS, Coordinates and
 * Keystroke render mods. The original classes depend on Badlion's private
 * Wrapper/event framework, so their HUD behavior is bridged to Forge events.
 */
@SideOnly(Side.CLIENT)
public final class BadlionHud {
    public static boolean fpsEnabled = true;
    public static boolean coordinatesEnabled = true;
    public static boolean keystrokesEnabled = true;

    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL || mc.thePlayer == null) {
            return;
        }

        int y = 4;
        if (fpsEnabled) {
            drawLabel("FPS: " + Minecraft.getDebugFPS(), 4, y);
            y += 13;
        }

        if (coordinatesEnabled) {
            int x = (int) Math.floor(mc.thePlayer.posX);
            int py = (int) Math.floor(mc.thePlayer.posY);
            int z = (int) Math.floor(mc.thePlayer.posZ);
            drawLabel("XYZ: " + x + " / " + py + " / " + z, 4, y);
        }

        if (keystrokesEnabled) {
            drawKeystrokes();
        }
    }

    private void drawLabel(String text, int x, int y) {
        int w = mc.fontRendererObj.getStringWidth(text);
        Gui.drawRect(x - 2, y - 2, x + w + 2, y + 10, 0x90000000);
        mc.fontRendererObj.drawStringWithShadow(text, x, y, 0xFFFFFFFF);
    }

    private void drawKeystrokes() {
        int x = 6;
        int y = 42;
        drawKey("W", x + 22, y, Keyboard.isKeyDown(Keyboard.KEY_W));
        drawKey("A", x, y + 14, Keyboard.isKeyDown(Keyboard.KEY_A));
        drawKey("S", x + 22, y + 14, Keyboard.isKeyDown(Keyboard.KEY_S));
        drawKey("D", x + 44, y + 14, Keyboard.isKeyDown(Keyboard.KEY_D));
        drawKey("LMB", x, y + 30, mc.gameSettings.keyBindAttack.isKeyDown());
        drawKey("RMB", x + 33, y + 30, mc.gameSettings.keyBindUseItem.isKeyDown());
    }

    private void drawKey(String label, int x, int y, boolean pressed) {
        int w = label.length() > 1 ? 30 : 20;
        Gui.drawRect(x, y, x + w, y + 12, pressed ? 0xCC3979C6 : 0xAA111111);
        int textWidth = mc.fontRendererObj.getStringWidth(label);
        mc.fontRendererObj.drawStringWithShadow(label, x + (w - textWidth) / 2, y + 2, 0xFFFFFFFF);
    }
}
