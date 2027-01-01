package dev.averneth.client;

import net.minecraft.client.MinecraftClient;

final class TargetDebug {
    private TargetDebug() {
    }

    static boolean visible(MinecraftClient client) {
        return client.getDebugHud().shouldShowDebugHud();
    }
}
