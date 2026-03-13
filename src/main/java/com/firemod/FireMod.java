package com.firemod;

import com.firemod.entity.ModEntities;
import com.firemod.item.ModItems;
import com.firemod.tab.ModTab;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("firemod")
public class FireMod {
    public static final String MOD_ID = "firemod";

    public FireMod() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(bus);
        ModItems.ITEMS.register(bus);
        ModTab.TABS.register(bus);
        bus.addListener(this::setup);
    }

    private void setup(final FMLCommonSetupEvent event) {
        ModEntities.registerSpawns();
    }
}
