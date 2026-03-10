package com.firemod.entity;

import com.firemod.FireMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biomes;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.common.world.BiomeModifications;
import net.minecraftforge.common.world.BiomeSelector;

@Mod.EventBusSubscriber(modid = FireMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, FireMod.MOD_ID);

    public static final RegistryObject<EntityType<FireSpiritEntity>> FIRE_SPIRIT =
        ENTITIES.register("fire_spirit", () ->
            EntityType.Builder.<FireSpiritEntity>of(
                FireSpiritEntity::new, MobCategory.CREATURE)
                .sized(0.8f, 1.2f)
                .build("fire_spirit")
        );

    public static void registerSpawns() {
        BiomeModifications.addSpawn(
            BiomeSelector.tag(net.minecraft.tags.BiomeTags.IS_NETHER)
                .or(ctx -> ctx.getBiomeKey().equals(Biomes.DESERT)),
            MobCategory.CREATURE,
            FIRE_SPIRIT.get(),
            8, 1, 2
        );
    }

    @SubscribeEvent
    public static void onAttributeCreate(EntityAttributeCreationEvent event) {
        event.put(FIRE_SPIRIT.get(), FireSpiritEntity.createAttributes().build());
    }
}
