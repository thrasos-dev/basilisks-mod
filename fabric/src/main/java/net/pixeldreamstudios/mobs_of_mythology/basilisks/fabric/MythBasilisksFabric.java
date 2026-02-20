package net.pixeldreamstudios.mobs_of_mythology.basilisks.fabric;

import net.fabricmc.api.ModInitializer;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;

public final class MythBasilisksFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        MythBasilisks.init();
    }
}
