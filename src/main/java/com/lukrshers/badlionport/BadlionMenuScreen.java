package com.lukrshers.badlionport;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public class BadlionMenuScreen extends GuiScreen {
    private boolean coordinatesEnabled = true;
    private boolean keystrokesEnabled = true;
    private boolean fpsEnabled = true;

    @Override
    public void initGui() {
        buttonList.clear();
        int center = width / 2;
        int top = height / 2 - 35;

        buttonList.add(new GuiButton(0, center - 100, top, 200, 20, label("Coordinates", coordinatesEnabled)));
        buttonList.add(new GuiButton(1, center - 100, top + 25, 200, 20, label("Keystrokes", keystrokesEnabled)));
        buttonList.add(new GuiButton(2, center - 100, top + 50, 200, 20, label("FPS", fpsEnabled)));
        buttonList.add(new GuiButton(3, center - 100, top + 85, 200, 20, "Close"));
    }

    private String label(String name, boolean enabled) {
        return name + ": " + (enabled ? "ON" : "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0:
                coordinatesEnabled = !coordinatesEnabled;
                break;
            case 1:
                keystrokesEnabled = !keystrokesEnabled;
                break;
            case 2:
                fpsEnabled = !fpsEnabled;
                break;
            case 3:
                mc.displayGuiScreen(null);
                return;
            default:
                return;
        }
        initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(width / 2 - 125, height / 2 - 85, width / 2 + 125, height / 2 + 115, 0xE6191B22);
        drawCenteredString(fontRendererObj, "BADLION CLIENT PORT", width / 2, height / 2 - 72, 0xFFFFFFFF);
        drawCenteredString(fontRendererObj, "Forge 1.8.9 adaptation - Right Shift", width / 2, height / 2 - 55, 0xFFB8B8B8);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
