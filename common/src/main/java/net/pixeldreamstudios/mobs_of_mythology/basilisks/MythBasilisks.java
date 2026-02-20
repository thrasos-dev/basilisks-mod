package net.pixeldreamstudios.mobs_of_mythology.basilisks;

import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import mod.azure.azurelib.common.internal.common.AzureLib;
import mod.azure.azurelib.common.internal.common.AzureLibMod;
import mod.azure.azurelib.common.internal.common.config.format.ConfigFormats;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.client.BasiliskRenderer;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.registry.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MythBasilisks {
    public static final String MOD_ID = "myth_basilisks";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static MythBasilisksConfig config;

    public static void init() {
        AzureLib.initialize();
        config = AzureLibMod.registerConfig(MythBasilisksConfig.class, ConfigFormats.properties()).getConfigInstance();
        EntityRegistry.init();
        ItemRegistry.init();
        TabRegistry.init();
    }

    public static void initClient() {
        EntityRendererRegistry.register(EntityRegistry.BASILISK, BasiliskRenderer::new);
    }
}
