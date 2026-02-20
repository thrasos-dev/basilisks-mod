package net.pixeldreamstudios.mobs_of_mythology.basilisks.registry;

import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;

public class TabRegistry {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(MythBasilisks.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> TAB =
            TABS.register("myth_basilisks_tab", () ->
                    CreativeTabRegistry.create(
                            Component.translatable("category.myth_basilisks"),
                            () -> new ItemStack(ItemRegistry.BASILISK_HEAD.get())));

    public static void init() {
        TABS.register();
    }
}
