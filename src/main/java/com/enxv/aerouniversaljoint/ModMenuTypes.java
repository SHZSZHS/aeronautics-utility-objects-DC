package com.enxv.aerouniversaljoint;

import com.enxv.aerouniversaljoint.content.DampingStressBearingMenu;
import com.enxv.aerouniversaljoint.content.HydraulicConnectionHeadMenu;
import com.enxv.aerouniversaljoint.content.UniversalJointMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public final class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(Registries.MENU, AeroUniversalJointMod.MOD_ID);

    public static final RegistryObject<MenuType<DampingStressBearingMenu>> DAMPING_STRESS_BEARING = MENU_TYPES.register(
            "damping_stress_bearing",
            () -> IForgeMenuType.create(DampingStressBearingMenu::new));

    public static final RegistryObject<MenuType<UniversalJointMenu>> UNIVERSAL_JOINT = MENU_TYPES.register(
            "universal_joint",
            () -> IForgeMenuType.create(UniversalJointMenu::new));

    public static final RegistryObject<MenuType<HydraulicConnectionHeadMenu>> HYDRAULIC_CONNECTION_HEAD = MENU_TYPES.register(
            "hydraulic_connection_head",
            () -> IForgeMenuType.create(HydraulicConnectionHeadMenu::new));

    private ModMenuTypes() {
    }

    public static void register(IEventBus modBus) {
        MENU_TYPES.register(modBus);
    }
}
