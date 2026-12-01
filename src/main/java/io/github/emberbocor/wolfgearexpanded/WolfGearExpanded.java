package io.github.emberbocor.wolfgearexpanded;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(WolfGearExpanded.MODID)
public class WolfGearExpanded {
    public static final String MODID = "wolfgearexpanded";
    public static final Logger LOGGER = LogUtils.getLogger();

    public WolfGearExpanded(IEventBus modEventBus, ModContainer modContainer) {
    }
}
