package com.hover.totem;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;

public class HoverTotemClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (client.player == null || client.currentScreen == null) {
                return;
            }

            if (client.player.getOffHandStack().isEmpty()
                    && client.player.getInventory().contains(Items.TOTEM_OF_UNDYING.getDefaultStack())) {

                // Hover detection will be added next.
            }
        });
    }
}
