
package br.seedget;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.network.chat.Component;

public final class SeedGetClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(ClientCommands.literal("seedget")
                .executes(context -> {

                    context.getSource().sendFeedback(
                        Component.literal("§8[§bSeedGet§8] §fSeedGet carregado!")
                    );

                    context.getSource().sendFeedback(
                        Component.literal("§7Localizador de estruturas em desenvolvimento.")
                    );

                    context.getSource().sendFeedback(
                        Component.literal("§7Seed privada de servidores não está disponível automaticamente.")
                    );

                    return 1;
                })
            )
        );
    }
}
