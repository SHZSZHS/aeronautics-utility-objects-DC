package com.enxv.aerouniversaljoint;

import com.enxv.aerouniversaljoint.client.AeroUniversalJointClient;
import com.enxv.aerouniversaljoint.network.AeroUniversalJointNetwork;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(AeroUniversalJointMod.MOD_ID)
public final class AeroUniversalJointMod {
    public static final String MOD_ID = "aeronautics_utility_objects";

    public AeroUniversalJointMod() {
        final IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.register(modBus);
        ModItems.register(modBus);
        ModBlockEntities.register(modBus);
        ModMenuTypes.register(modBus);
        ModCreativeTabs.register(modBus);
        AeroUniversalJointNetwork.register(modBus);
        AeroUniversalJointCommonEvents.register();
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, AeroUniversalJointConfig.SERVER_SPEC);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            AeroUniversalJointClient.init(modBus);
        }
    }
}