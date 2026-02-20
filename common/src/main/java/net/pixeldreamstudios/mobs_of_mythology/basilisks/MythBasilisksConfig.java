package net.pixeldreamstudios.mobs_of_mythology.basilisks;

import mod.azure.azurelib.common.api.common.config.Config;
import mod.azure.azurelib.common.internal.common.config.Configurable;

@Config(id = MythBasilisks.MOD_ID)
public class MythBasilisksConfig {
    @Configurable
    @Configurable.Synchronized
    @Configurable.DecimalRange(min = 1)
    public double basiliskHealth = 100.0;

    @Configurable
    @Configurable.Synchronized
    @Configurable.DecimalRange(min = 1)
    public double basiliskAttackDamage = 8.0;

    @Configurable @Configurable.Synchronized public int basiliskSpawnWeight = 10;
}
