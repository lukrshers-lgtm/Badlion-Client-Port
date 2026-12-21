package com.lukrshers.badlionport;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

/** Forge-native menu screens which render the repository's original Badlion menu artwork. */
class BadlionHomeMenu extends GuiScreen {
    private static final ResourceLocation LOGO = tex("home/bl-client-logo.png");
    private static final ResourceLocation BUTTON = tex("home/regular-button.svg_large.png");
    private static final ResourceLocation HOVER = tex("home/hoverstate-button.svg_large.png");
    private static final ResourceLocation SINGLE = tex("home/singleplayer-icon.svg_large.png");
    private static final ResourceLocation MULTI = tex("home/multiplayer-icon.svg_large.png");
    private static final ResourceLocation EARTH = tex("home/earth-icon.svg_large.png");

    private static ResourceLocation tex(String path) {
        return new ResourceLocation("textures/menu/" + path);
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int center = width / 2;
        int top = Math.max(90, height / 2 - 55);
        buttonList.add(new ArtworkButton(0, center - 205, top, 190, 48, "SINGLEPLAYER", BUTTON, HOVER, SINGLE));
        buttonList.add(new ArtworkButton(1, center + 15, top, 190, 48, "MULTIPLAYER", BUTTON, HOVER, MULTI));
        buttonList.add(new ArtworkButton(2, center - 205, top + 62, 190, 48, "OPTIONS", BUTTON, HOVER, null));
        buttonList.add(new ArtworkButton(3, center + 15, top + 62, 190, 48, "QUIT GAME", BUTTON, HOVER, null));
        buttonList.add(new ArtworkButton(4, center - 95, top + 124, 190, 42, "SERVER / REALMS", BUTTON, HOVER, EARTH));
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0xFF101218);
        drawGradientRect(0, 0, width, height, 0xD9101118, 0xF5080A0F);
        mc.getTextureManager().bindTexture(LOGO);
        Gui.drawModalRectWithCustomSizedTexture(width / 2 - 100, 28, 0, 0, 200, 54, 200, 54);
        drawCenteredString(fontRendererObj, "BADLION CLIENT", width / 2, 84, 0xFFFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
        drawString(fontRendererObj, "Badlion Client Port  •  Minecraft 1.8.9", 8, height - 14, 0xFF8A909C);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0: mc.displayGuiScreen(new GuiSelectWorld(this)); break;
            case 1: mc.displayGuiScreen(new GuiMultiplayer(this)); break;
            case 2: mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings)); break;
            case 3: mc.shutdown(); break;
            case 4: mc.displayGuiScreen(new GuiMultiplayer(this)); break;
            default: break;
        }
    }

    @Override
    public void on目() { }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}

class BadlionPauseMenu extends GuiScreen {
    private static final ResourceLocation HEADER = new ResourceLocation("textures/menu/esc/menu-header.svg_large.png");
    private static final ResourceLocation BUTTON = new ResourceLocation("textures/menu/esc/regular-size-button.svg_large.png");
    private static final ResourceLocation HOVER = new ResourceLocation("textures/menu/esc/hover-state-button.svg_large.png");
    private static final ResourceLocation BACK = new ResourceLocation("textures/menu/esc/back-to-game-button.svg_large.png");
    private static final ResourceLocation DISCONNECT = new ResourceLocation("textures/menu/esc/disconnect-button.svg_large.png");
    private GuiScreen parent;

    @Override
    public void initGui() {
        parent = null;
        buttonList.clear();
        int x = width / 2 - 100;
        int y = height / 2 - 48;
        buttonList.add(new ArtworkButton(0, x, y, 200, 42, "BACK TO GAME", BUTTON, HOVER, BACK));
        buttonList.add(new ArtworkButton(1, x, y + 52, 200, 42, "ACHIEVEMENTS", BUTTON, HOVER, null));
        buttonList.add(new ArtworkButton(2, x, y + 104, 200, 42, "STATISTICS", BUTTON, HOVER, null));
        buttonList.add(new ArtworkButton(3, x, y + 156, 200, 42, "OPTIONS", BUTTON, HOVER, null));
        buttonList.add(new ArtworkButton(4, x, y + 208, 200, 42, "DISCONNECT", BUTTON, HOVER, DISCONNECT));
        if (height < y + 250) {
            int step = Math.max(34, (height - y - 12) / 5);
            for (int i = 0; i < buttonList.size(); i++) {
                GuiButton b = (GuiButton) buttonList.get(i);
                b.yPosition = y + i * step;
                b.height = Math.min(42, step - 4);
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0xB8000000);
        mc.getTextureManager().bindTexture(HEADER);
        Gui.drawModalRectWithCustomSizedTexture(width / 2 - 110, 25, 0, 0, 220, 48, 220, 48);
        drawCenteredString(fontRendererObj, "GAME MENU", width / 2, 80, 0xFFFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0: mc.displayGuiScreen(null); break;
            case 1: mc.displayGuiScreen(new net.minecraft.client.gui.GuiAchievements(this, mc.thePlayer.getStatFileWriter())); break;
            case 2: mc.displayGuiScreen(new net.minecraft.client.gui.GuiStats(this, mc.thePlayer.getStatFileWriter())); break;
            case 3: mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings)); break;
            case 4:
                if (mc.theWorld != null) mc.theWorld.sendQuittingDisconnectingPacket();
                mc.loadWorld(null);
                mc.displayGuiScreen(new GuiMainMenu());
                break;
            default: break;
        }
    }

    @Override
    public boolean doesGuiPauseGame() { return true; }
}

/** A clickable vanilla button skinned with the supplied Badlion button and icon PNGs. */
class ArtworkButton extends GuiButton {
    private final ResourceLocation normal;
    private final ResourceLocation hover;
    private final ResourceLocation icon;

    ArtworkButton(int id, int x, int y, int width, int height, String label,
                  ResourceLocation normal, ResourceLocation hover, ResourceLocation icon) {
        super(id, x, y, width, height, label);
        this.normal = normal;
        this.hover = hover;
        this.icon = icon;
    }

    @Override
    public void drawButton(net.minecraft.client.Minecraft mc, int mouseX, int mouseY) {
        if (!visible) return;
        hovered = mouseX >= xPosition && mouseY >= yPosition
                && mouseX < xPosition + width && mouseY < yPosition + height;
        mc.getTextureManager().bindTexture(hovered ? hover : normal);
        Gui.drawModalRectWithCustomSizedTexture(xPosition, yPosition, 0, 0, width, height, width, height);
        int textX = xPosition + width / 2;
        if (icon != null) {
            mc.getTextureManager().bindTexture(icon);
            Gui.drawModalRectWithCustomSizedTexture(xPosition + 13, yPosition + (height - 25) / 2,
                    0, 0, 25, 25, 25, 25);
            textX += 8;
        }
        drawCenteredString(mc.fontRendererObj, displayString, textX, yPosition + (height - 8) / 2,
                enabled ? (hovered ? 0xFFFFFFFF : 0xFFE5E8EF) : 0xFF777777);
    }
}