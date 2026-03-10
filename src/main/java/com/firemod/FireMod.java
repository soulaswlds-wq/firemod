package com.firemod;

import com.firemod.entity.ModEntities;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("firemod")
public class FireMod {
    public static final String MOD_ID = "firemod";

    public FireMod() {
        FMLJavaModLoadingContext.get().getModEventBus()
            .addListener(this::setup);
        ModEntities.ENTITIES.register(
            FMLJavaModLoadingContext.get().getModEventBus()
        );
    }

    private void setup(final FMLCommonSetupEvent event) {
        ModEntities.registerSpawns();
    }
}
