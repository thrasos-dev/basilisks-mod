package net.pixeldreamstudios.mobs_of_mythology.basilisks.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;

public final class MythBasilisksFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MythBasilisks.initClient();
    }
}
