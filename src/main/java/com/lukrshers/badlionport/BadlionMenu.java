package com.lukrshers.badlionport;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

import java.io.IOException;

/**
 * Forge adapter for the Badlion slideout.
 *
 * The dimensions, texture paths, tab artwork, tile artwork and toggle artwork
 * are taken from the original Badlion source in net.badlion.client.gui.slideout
 * (SlideoutGUI and ModButton). The standalone Wrapper/profile/event runtime is
 * deliberately not loaded inside Forge; the three supported render mods are
 * connected to Forge events in BadlionPort.
 */
public class BadlionMenu extends GuiScreen {
    private static final int PANEL_WIDTH = 165;
    private static final ResourceLocation HEADER =
            new ResourceLocation("textures/slideout/mods/BL-menu-header.svg_large_sizable.png");
    private static final ResourceLocation MODS_TAB =
            new ResourceLocation("textures/slideout/mods/MODS.svg_large.png");
    private static final ResourceLocation MODS_UNDERLINE =
            new ResourceLocation("textures/slideout/mods/blue-underline.svg_large.png");
    private static final ResourceLocation TILE =
            new ResourceLocation("textures/slideout/mods/toggle-box.svg_large.png");
    private static final ResourceLocation SWITCH_ON =
            new ResourceLocation("textures/slideout/mods/on-button.svg_large.png");
    private static final ResourceLocation SWITCH_OFF =
            new ResourceLocation("textures/slideout/mods/off-button.svg_large.png");

    private static final ModTile[] MODS = new ModTile[] {
            new ModTile("Show FPS", "showfps", 0),
            new ModTile("Coordinates", "coordinates", 1),
            new ModTile("Keystroke", "keystroke", 2)
    };

    private final GuiScreen parent;
    private int panelLeft;
    private int panelTop;
    private int scroll;
    private int panelHeight;

    public BadlionMenu(GuiScreen parent) {
        this.parent = parent;
    }

    @Override
    public void initGui() {
        panelLeft = Math.max(0, width - PANEL_WIDTH);
        panelTop = 0;
        panelHeight = height;
        scroll = 0;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        Gui.drawRect(panelLeft, panelTop, width, height, 0xE8101116);

        // Original Badlion slideout header and MODS tab.
        mc.getTextureManager().bindTexture(HEADER);
        Gui.drawModalRectWithCustomSizedTexture(panelLeft, 0, 0, 0, 61, 24, 61, 24);
        Gui.drawRect(panelLeft + 61, 0, width, 24, 0xFF25272D);
        mc.getTextureManager().bindTexture(MODS_TAB);
        Gui.drawModalRectWithCustomSizedTexture(panelLeft + 64, 5, 0, 0, 48, 12, 48, 12);
        mc.getTextureManager().bindTexture(MODS_UNDERLINE);
        Gui.drawModalRectWithCustomSizedTexture(panelLeft + 50, 15, 0, 0, 50, 10, 50, 10);

        drawString(fontRendererObj, "MODS", panelLeft + 10, 31, 0xFFFFFFFF);
        drawString(fontRendererObj, "Enable or disable Badlion HUD mods", panelLeft + 10, 43, 0xFF9AA0AA);

        int tileWidth = 70;
        int tileHeight = 83;
        int gap = 7;
        int startX = panelLeft + 7;
        int startY = 61 - scroll;

        for (int i = 0; i < MODS.length; i++) {
            int col = i % 2;
            int row = i / 2;
            int x = startX + col * (tileWidth + gap);
            int y = startY + row * (tileHeight + 6);
            if (y + tileHeight < 58 || y > height) continue;
            drawModTile(MODS[i], x, y, tileWidth, tileHeight, mouseX, mouseY);
        }

        drawRect(panelLeft, height - 19, width, height, 0xFF17191E);
        drawCenteredString(fontRendererObj, "RIGHT SHIFT  /  ESC  TO CLOSE",
                panelLeft + PANEL_WIDTH / 2, height - 13, 0xFF9299A5);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawModTile(ModTile tile, int x, int y, int w, int h, int mouseX, int mouseY) {
        boolean hover = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
        Gui.drawRect(x, y, x + w, y + h, hover ? 0xFF30343D : 0xFF242830);

        ResourceLocation icon = new ResourceLocation(
                "textures/slideout/mods/icons/" + tile.iconName + ".svg_large.png");
        mc.getTextureManager().bindTexture(TILE);
        Gui.drawModalRectWithCustomSizedTexture(x + 3, y + 3, 0, 0, w - 6, h - 6, w - 6, h - 6);

        // The original ModButton uses the same icon naming convention.
        mc.getTextureManager().bindTexture(icon);
        Gui.drawModalRectWithCustomSizedTexture(x + 17, y + 10, 0, 0, 36, 30, 36, 30);

        drawCenteredString(fontRendererObj, tile.name, x + w / 2, y + 46, 0xFFE8EAF0);

        boolean enabled = isEnabled(tile.id);
        mc.getTextureManager().bindTexture(enabled ? SWITCH_ON : SWITCH_OFF);
        Gui.drawModalRectWithCustomSizedTexture(x + 20, y + 62, 0, 0, 30, 10, 30, 10);
    }

    private boolean isEnabled(int id) {
        if (id == 0) return BadlionPort.showFps;
        if (id == 1) return BadlionPort.showCoordinates;
        return BadlionPort.showKeystrokes;
    }

    private void toggle(int id) {
        if (id == 0) BadlionPort.showFps = !BadlionPort.showFps;
        else if (id == 1) BadlionPort.showCoordinates = !BadlionPort.showCoordinates;
        else BadlionPort.showKeystrokes = !BadlionPort.showKeystrokes;
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton == 0) {
            int tileWidth = 70;
            int tileHeight = 83;
            int gap = 7;
            int startX = panelLeft + 7;
            int startY = 61 - scroll;
            for (int i = 0; i < MODS.length; i++) {
                int x = startX + (i % 2) * (tileWidth + gap);
                int y = startY + (i / 2) * (tileHeight + 6);
                if (mouseX >= x && mouseX <= x + tileWidth
                        && mouseY >= y && mouseY <= y + tileHeight) {
                    toggle(MODS[i].id);
                    return;
                }
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int wheel = org.lwjgl.input.Mouse.getEventDWheel();
        if (wheel != 0) {
            scroll = Math.max(0, Math.min(100, scroll + (wheel > 0 ? -18 : 18)));
        }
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

    private static final class ModTile {
        private final String name;
        private final String iconName;
        private final int id;

        private ModTile(String name, String iconName, int id) {
            this.name = name;
            this.iconName = iconName;
            this.id = id;
        }
    }
}
