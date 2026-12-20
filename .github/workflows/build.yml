package com.example.gamemenu;

import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.common.NeoForge;

// dist = Dist.CLIENT: мод загружается только на клиенте
@Mod(value = GameMenuMod.MOD_ID, dist = Dist.CLIENT)
public class GameMenuMod {
    public static final String MOD_ID = "gamemenu";

    public GameMenuMod() {
        NeoForge.EVENT_BUS.addListener(this::onRegisterClientCommands);
    }

    private void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(
            Commands.literal("game").executes(context -> {
                Minecraft.getInstance().setScreen(new GameModesScreen());
                return 1;
            })
        );
    }
}
