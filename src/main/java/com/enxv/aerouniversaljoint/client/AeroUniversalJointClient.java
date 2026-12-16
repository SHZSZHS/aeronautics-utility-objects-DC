package com.enxv.aerouniversaljoint.client;

import com.enxv.aerouniversaljoint.ModBlockEntities;
import com.enxv.aerouniversaljoint.ModMenuTypes;
import com.enxv.aerouniversaljoint.content.ponder.AeroUniversalJointPonderPlugin;
import com.enxv.aerouniversaljoint.content.DampingStressBearingRenderer;
import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadRenderer;
import com.enxv.aerouniversaljoint.content.HydraulicRegulatorRenderer;
import com.enxv.aerouniversaljoint.content.UniversalJointRenderer;
import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public final class AeroUniversalJointClient {
    private AeroUniversalJointClient() {
    }

    public static void init(IEventBus modBus) {
        PonderIndex.addPlugin(new AeroUniversalJointPonderPlugin());
        AeroUniversalJointPartials.init();
        modBus.addListener(AeroUniversalJointClient::registerRenderers);
        modBus.addListener(AeroUniversalJointClient::clientSetup);
        MinecraftForge.EVENT_BUS.addListener(ConnectionPreviewRenderer::render);
        MinecraftForge.EVENT_BUS.addListener(HydraulicRodTargeting::render);
        MinecraftForge.EVENT_BUS.addListener(HydraulicRodTargeting::onInteraction);
        MinecraftForge.EVENT_BUS.addListener(HydraulicRodTargeting::onClientTick);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.UNIVERSAL_JOINT.get(), UniversalJointRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.HYDRAULIC_CONNECTION_HEAD.get(), HydraulicConnectionHeadRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DAMPING_STRESS_BEARING.get(), DampingStressBearingRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.HYDRAULIC_REGULATOR.get(), HydraulicRegulatorRenderer::new);
    }

    /** 1.20.1 has no {@code RegisterMenuScreensEvent}; screens are registered during client setup. */
    private static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenuTypes.DAMPING_STRESS_BEARING.get(), DampingStressBearingScreen::new);
            MenuScreens.register(ModMenuTypes.UNIVERSAL_JOINT.get(), UniversalJointScreen::new);
            MenuScreens.register(ModMenuTypes.HYDRAULIC_CONNECTION_HEAD.get(), HydraulicConnectionHeadScreen::new);
        });
    }
}
