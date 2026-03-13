package com.firemod.tab;

import com.firemod.FireMod;
import com.firemod.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FireMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> FIRE_TAB =
        TABS.register("fire_tab", () ->
            CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.firemod"))
                .icon(() -> ModItems.FIRE_SPIRIT_EGG.get().getDefaultInstance())
                .displayItems((params, output) -> {
                    output.accept(ModItems.FIRE_SPIRIT_EGG.get());
                })
                .build()
        );
}
