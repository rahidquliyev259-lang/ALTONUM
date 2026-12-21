package com.altonum.client;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public class AltonumMenu extends GuiScreen {
    private static final int FPS_BUTTON = 1;
    private static final int COORDS_BUTTON = 2;

    @Override
    public void initGui() {
        int w = 170;
        int x = (this.width - w) / 2;
        int y = this.height / 2 - 20;
        this.buttonList.clear();
        this.buttonList.add(new GuiButton(FPS_BUTTON, x, y, w, 20, fpsLabel()));
        this.buttonList.add(new GuiButton(COORDS_BUTTON, x, y + 25, w, 20, coordsLabel()));
        this.buttonList.add(new GuiButton(3, x, y + 55, w, 20, "CLOSE"));
    }

    private String fpsLabel() {
        return "FPS HUD: " + (Altonum.isFpsEnabled() ? "ON" : "OFF");
    }

    private String coordsLabel() {
        return "Coordinates: " + (Altonum.isCoordsEnabled() ? "ON" : "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == FPS_BUTTON) Altonum.toggleFps();
        if (button.id == COORDS_BUTTON) Altonum.toggleCoords();
        if (button.id == 3) {
            this.mc.displayGuiScreen(null);
            return;
        }
        this.initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        drawCenteredString(this.fontRenderer, "ALTONUM", this.width / 2, this.height / 2 - 55, 0xFFFFFF);
        drawCenteredString(this.fontRenderer, "Client menu  |  Right Shift", this.width / 2, this.height / 2 - 42, 0xAAAAAA);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
