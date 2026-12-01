package com.jaquadro.minecraft.gardenstuff.integration;

import net.minecraft.block.Block;

import com.jaquadro.minecraft.gardenapi.api.GardenAPI;
import com.jaquadro.minecraft.gardenapi.api.component.ILanternSource;
import com.jaquadro.minecraft.gardenstuff.integration.lantern.ThaumcraftCandleSource;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;

public class ThaumcraftIntegration {

    public static final String MOD_ID = "Thaumcraft";

    public static void init() {
        if (!Loader.isModLoaded(MOD_ID)) return;

        Block blockCandle = GameRegistry.findBlock(ThaumcraftIntegration.MOD_ID, "blockCandle");
        // 模组在但方块找不到（改名/被禁用）时直接跳过，别让 ThaumcraftCandleSource 在构造里 NPE
        if (blockCandle == null) return;

        ILanternSource candleSource = new ThaumcraftCandleSource(blockCandle);

        GardenAPI.instance()
            .registries()
            .lanternSources()
            .registerLanternSource(candleSource);
    }
}
