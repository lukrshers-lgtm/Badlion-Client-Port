package com.lukrshers.badlionport;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

import java.io.IOException;

/**
 * Forge-facing menu screen. Uses the Badlion menu textures shipped in this
 * repository; the standalone slideout runtime is not required.
 */
public class BadlionMenu extends GuiScreen {
    private static final ResourceLocation HEADER =
            new ResourceLocation("textures/slideout/mods/BL-menu-header.svg_large_sizable.png");
    private static final ResourceLocation MODS =
            new ResourceLocation("textures/slideout/mods/MODS.svg_large.png");
    private static final ResourceLocation UNDERLINE =
            new ResourceLocation("textures/slideout/mods/blue-underline.svg_large.png");
    private int left;
    private int top;
    private final GuiScreen parent;

    public BadlionMenu(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        left = Math.max(8, (width - 165) / 2);
        top = Math.max(8, (height - 220) / 2);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        Gui.drawRect(left, top, left + 165, top + 220, 0xE8101218);
        mc.getTextureManager().bindTexture(HEADER);
        Gui.drawModalRectWithCustomSizedTexture(left, top, 0, 0, 61, 24, 61, 24);
        Gui.drawRect(left + 61, top, left + 165, top + 24, 0xFF252A33);
        mc.getTextureManager().bindTexture(MODS);
        Gui.drawModalRectWithCustomSizedTexture(left + 8, top + 34, 0, 0, 48, 12, 48, 12);
        mc.getTextureManager().bindTexture(UNDERLINE);
        Gui.drawModalRectWithCustomSizedTexture(left + 8, top + 49, 0, 0, 100, 20, 100, 20);

        drawString(fontRendererObj, "HUD", left + 10, top + 65, 0xFFFFFF);
        drawToggle("Show FPS", BadlionPort.showFps, left + 10, top + 84, mouseX, mouseY);
        drawToggle("Coordinates", BadlionPort.showCoordinates, left + 10, top + 112, mouseX, mouseY);
        drawToggle("Keystrokes", BadlionPort.showKeystrokes, left + 10, top + 140, mouseX, mouseY);
        drawCenteredString(fontRendererObj, "Right Shift to open/close", left + 82, top + 190, 0xAAB2C0);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawToggle(String label, boolean enabled, int x, int y, int mouseX, int mouseY) {
        boolean hover = mouseX >= x && mouseX <= x + 145 && mouseY >= y && mouseY <= y + 22;
        Gui.drawRect(x, y, x + 145, y + 22, hover ? 0xFF303846 : 0xFF202630);
        drawString(fontRendererObj, label, x + 7, y + 7, 0xFFE8EAF0);
        int color = enabled ? 0xFF36C98F : 0xFF737B87;
        Gui.drawRect(x + 112, y + 5, x + 138, y + 17, color);
        Gui.drawRect(enabled ? x + 126 : x + 114, y + 6, enabled ? x + 136 : x + 124, y + 16, 0xFFFFFFFF);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton == 0) {
            int x = left + 10;
            if (mouseX >= x && mouseX <= x + 145) {
                if (mouseY >= top + 84 && mouseY <= top + 106) BadlionPort.showFps = !BadlionPort.showFps;
                if (mouseY >= top + 112 && mouseY <= top + 134) BadlionPort.showCoordinates = !BadlionPort.showCoordinates;
                if (mouseY >= top + 140 && mouseY <= top + 162) BadlionPort.showKeystrokes = !BadlionPort.showKeystrokes;
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == Keyboard.KEY_ESCAPE || keyCode == Keyboard.KEY_RSHIFT) {
            mc.displayGuiScreen(parent);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}