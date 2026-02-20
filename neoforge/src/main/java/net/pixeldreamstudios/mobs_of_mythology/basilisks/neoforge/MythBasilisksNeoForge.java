package net.pixeldreamstudios.mobs_of_mythology.basilisks.neoforge;

import dev.architectury.utils.EnvExecutor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;

@Mod(MythBasilisks.MOD_ID)
public final class MythBasilisksNeoForge {
    public MythBasilisksNeoForge() {
        MythBasilisks.init();
        EnvExecutor.runInEnv(Dist.CLIENT, () -> MythBasilisks::initClient);
    }
}
