package net.pixeldreamstudios.mobs_of_mythology.basilisks.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;

public record TagRegistry() {
    public static TagKey<Biome> BASILISK_BIOMES =
            TagKey.create(Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath(MythBasilisks.MOD_ID, "basilisks_spawn_in"));
}
