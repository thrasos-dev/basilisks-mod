package net.pixeldreamstudios.mobs_of_mythology.basilisks.registry;

import dev.architectury.registry.level.biome.BiomeModifications;
import dev.architectury.registry.level.entity.EntityAttributeRegistry;
import dev.architectury.registry.level.entity.SpawnPlacementsRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.Heightmap;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.entity.BasiliskEntity;

public class EntityRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(MythBasilisks.MOD_ID, Registries.ENTITY_TYPE);

    public static final RegistrySupplier<EntityType<BasiliskEntity>> BASILISK =
            ENTITIES.register("basilisk", () ->
                    EntityType.Builder.of(BasiliskEntity::new, MobCategory.MONSTER)
                            .sized(2.0f, 1.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(MythBasilisks.MOD_ID, "basilisk").toString()));

    private static void initSpawns() {
        SpawnPlacementsRegistry.register(
                EntityRegistry.BASILISK,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules);
        BiomeModifications.addProperties(
                b -> b.hasTag(TagRegistry.BASILISK_BIOMES),
                (ctx, b) -> b.getSpawnProperties()
                        .addSpawn(MobCategory.MONSTER,
                                new MobSpawnSettings.SpawnerData(
                                        BASILISK.get(), MythBasilisks.config.basiliskSpawnWeight, 1, 1)));
    }

    private static void initAttributes() {
        EntityAttributeRegistry.register(BASILISK, BasiliskEntity::createAttributes);
    }

    public static void init() {
        ENTITIES.register();
        initAttributes();
        initSpawns();
    }
}
