package net.pixeldreamstudios.mobs_of_mythology.basilisks.registry;

import dev.architectury.core.item.ArchitecturySpawnEggItem;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(MythBasilisks.MOD_ID, Registries.ITEM);

    public static final RegistrySupplier<Item> BASILISK_SPAWN_EGG =
            ITEMS.register("basilisk_spawn_egg", () ->
                    new ArchitecturySpawnEggItem(
                            EntityRegistry.BASILISK,
                            0x586e7a,
                            0x323847,
                            new Item.Properties().arch$tab(TabRegistry.TAB)));

    public static final RegistrySupplier<Item> BASILISK_HEAD =
            ITEMS.register("basilisk_head", () ->
                    new Item(new Item.Properties().stacksTo(1).arch$tab(TabRegistry.TAB)));

    public static void init() {
        ITEMS.register();
    }
}
