package br.seedget;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.minecraft.network.chat.Component;

public final class SeedGetClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(ClientCommandManager.literal("seedget")
                .executes(context -> {
                    var player = context.getSource().getPlayer();
                    player.sendSystemMessage(Component.literal("§8[§bSeedGet§8] §fSeedGet carregado!"));
                    player.sendSystemMessage(Component.literal("§7Este protótipo não consegue revelar seeds protegidas de servidores."));
                    player.sendSystemMessage(Component.literal("§7Use uma seed conhecida/autorizada para adicionar o localizador de estruturas."));
                    return 1;
                })
            )
        );
    }
}
