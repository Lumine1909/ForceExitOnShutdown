package io.github.lumine1909.feos;

import net.fabricmc.api.ModInitializer;

public final class FabricEntrypoint implements ModInitializer {

    @Override
    public void onInitialize() {
        System.out.println("[ForceExitOnShutdown] Initializing");
    }
}
