package com.example.gamemenu;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientChatEvent;
import net.neoforged.neoforge.common.NeoForge;

// dist = Dist.CLIENT: мод загружается только на клиенте
@Mod(value = GameMenuMod.MOD_ID, dist = Dist.CLIENT)
public class GameMenuMod {
    public static final String MOD_ID = "gamemenu";

    public GameMenuMod() {
        NeoForge.EVENT_BUS.addListener(this::onClientChat);
    }

    private void onClientChat(ClientChatEvent event) {
        if (event.getMessage().trim().equalsIgnoreCase("/game")) {
            // Не отправляем сообщение на сервер
            event.setCanceled(true);
            Minecraft.getInstance().setScreen(new GameModesScreen());
        }
    }
}
