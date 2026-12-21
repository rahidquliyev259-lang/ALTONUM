package com.altonum.client;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;

public class AltonumMenu extends GuiScreen {

    @Override
    public void initGui() {
        buttonList.clear();
        buttonList.add(new GuiButton(1, width / 2 - 100, height / 2 - 10, 200, 25, "Close"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 1) {
            Minecraft.getMinecraft().displayGuiScreen(null);
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();

        drawCenteredString(fontRenderer, "ALTONUM CLIENT", width / 2, height / 2 - 60, 0xAA55FF);
        drawCenteredString(fontRenderer, "Forge 1.12.2", width / 2, height / 2 - 40, 0xFFFFFF);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
