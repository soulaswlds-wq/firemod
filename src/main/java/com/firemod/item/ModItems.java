package com.firemod.item;

import com.firemod.FireMod;
import com.firemod.entity.ModEntities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, FireMod.MOD_ID);

    public static final RegistryObject<Item> FIRE_SPIRIT_EGG =
        ITEMS.register("fire_spirit_spawn_egg", () ->
            new SpawnEggItem(ModEntities.FIRE_SPIRIT.get(),
                0xFF4500, 0xFFD700,
                new Item.Properties())
        );
}
