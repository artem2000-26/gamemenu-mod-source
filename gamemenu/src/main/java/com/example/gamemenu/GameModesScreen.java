package com.example.gamemenu;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class GameModesScreen extends Screen {

    public GameModesScreen() {
        super(Component.literal("Режимы игры"));
    }

    @Override
    protected void init() {
        int buttonWidth = 200;
        int buttonHeight = 20;

        addRenderableWidget(
            Button.builder(Component.literal("игра номер 1"), button -> {
                // Пока пусто: сюда потом добавим логику режима
            })
            .bounds(width / 2 - buttonWidth / 2, height / 2 - buttonHeight / 2, buttonWidth, buttonHeight)
            .build()
        );
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 50, 0xFFFFFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
