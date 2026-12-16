package com.enxv.aerouniversaljoint;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.enxv.aerouniversaljoint.content.DampingStressBearingBlockItem;
import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadBlockItem;
import com.enxv.aerouniversaljoint.content.HydraulicRegulatorBlockItem;
import com.enxv.aerouniversaljoint.content.HydraulicRodItem;
import com.enxv.aerouniversaljoint.content.UniversalJointBlockItem;
import com.enxv.aerouniversaljoint.content.UniversalJointRodItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AeroUniversalJointMod.MOD_ID);

    public static final RegistryObject<UniversalJointBlockItem> UNIVERSAL_JOINT = ITEMS.register(
            "universal_joint",
            () -> new UniversalJointBlockItem(ModBlocks.UNIVERSAL_JOINT.get(), new Item.Properties()));

    public static final RegistryObject<UniversalJointBlockItem> BRASS_UNIVERSAL_JOINT = ITEMS.register(
            "brass_universal_joint",
            () -> new UniversalJointBlockItem(ModBlocks.BRASS_UNIVERSAL_JOINT.get(), new Item.Properties()));

    public static final RegistryObject<DampingStressBearingBlockItem> DAMPING_STRESS_BEARING = ITEMS.register(
            "damping_stress_bearing",
            () -> new DampingStressBearingBlockItem(ModBlocks.DAMPING_STRESS_BEARING.get(), new Item.Properties()));

    public static final RegistryObject<HydraulicConnectionHeadBlockItem> HYDRAULIC_CONNECTION_HEAD = ITEMS.register(
            "hydraulic_connection_head",
            () -> new HydraulicConnectionHeadBlockItem(ModBlocks.HYDRAULIC_CONNECTION_HEAD.get(), new Item.Properties()));

    public static final RegistryObject<HydraulicConnectionHeadBlockItem> HYDRAULIC_HINGE_HEAD = ITEMS.register(
            "hydraulic_hinge_head",
            () -> new HydraulicConnectionHeadBlockItem(ModBlocks.HYDRAULIC_HINGE_HEAD.get(), new Item.Properties(),
                    "tooltip.aeronautics_utility_objects.hydraulic_hinge_head_hint",
                    "tooltip.aeronautics_utility_objects.hydraulic_hinge_head_range"));

    public static final RegistryObject<HydraulicConnectionHeadBlockItem> BRASS_HYDRAULIC_HINGE_HEAD = ITEMS.register(
            "brass_hydraulic_hinge_head",
            () -> new HydraulicConnectionHeadBlockItem(ModBlocks.BRASS_HYDRAULIC_HINGE_HEAD.get(), new Item.Properties(),
                    "tooltip.aeronautics_utility_objects.brass_hydraulic_hinge_head_hint",
                    "tooltip.aeronautics_utility_objects.brass_hydraulic_hinge_head_range"));

    public static final RegistryObject<HydraulicRegulatorBlockItem> HYDRAULIC_REGULATOR = ITEMS.register(
            "hydraulic_regulator",
            () -> new HydraulicRegulatorBlockItem(ModBlocks.HYDRAULIC_REGULATOR.get(), new Item.Properties()));

    public static final RegistryObject<UniversalJointRodItem> UNIVERSAL_JOINT_ROD = ITEMS.register(
            "universal_joint_rod",
            () -> new UniversalJointRodItem(new Item.Properties().stacksTo(16), true));

    public static final RegistryObject<UniversalJointRodItem> ANDESITE_UNIVERSAL_JOINT_ROD = ITEMS.register(
            "universal_joint_rod2",
            () -> new UniversalJointRodItem(new Item.Properties().stacksTo(16), false));

    public static final RegistryObject<HydraulicRodItem> HYDRAULIC_ROD = ITEMS.register(
            "hydraulic_rod",
            () -> new HydraulicRodItem(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<HydraulicRodItem> CREATIVE_HYDRAULIC_ROD = ITEMS.register(
            "creative_hydraulic_rod",
            () -> new HydraulicRodItem(new Item.Properties().stacksTo(16), true));

    public static final RegistryObject<HydraulicRodItem> GIANT_HYDRAULIC_ROD = ITEMS.register(
            "giant_hydraulic_rod",
            () -> new HydraulicRodItem(new Item.Properties().stacksTo(16), false, true));

    private ModItems() {
    }

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }
}

