package com.jaquadro.minecraft.gardencore.api;

import com.jaquadro.minecraft.gardencore.Constants;
import com.jaquadro.minecraft.gardentrees.core.ModBlocks;

import cpw.mods.fml.common.Loader;
import ganymedes01.etfuturum.api.StrippedLogRegistry;

public class StrippedThinLogRegistry extends StrippedLogRegistry {

    public static void init() {
        // 本类继承自 Et Futurum 的 StrippedLogRegistry，只有 EF 在场时才会被加载和调用。
        // 下面的方块在对应联动模组缺席时是 null（ModBlocks 里根本不注册），这里再挡一层。
        if (ModBlocks.thinLog == null || ModBlocks.thinLogFence == null
            || ModBlocks.strippedThinLog == null
            || ModBlocks.strippedThinLogFence == null) return;

        for (int i = 0; i < Constants.woodTypes.length; i++) addLog(ModBlocks.thinLog, i, ModBlocks.strippedThinLog, i);
        for (int i = 0; i < Constants.woodTypes.length; i++)
            addLog(ModBlocks.thinLogFence, i, ModBlocks.strippedThinLogFence, i);
        if (Loader.isModLoaded("BiomesOPlenty") && ModBlocks.thinLogBop != null
            && ModBlocks.strippedThinLogBop != null) {
            for (int i = 0; i < Constants.bopWoodTypes.length; i++)
                addLog(ModBlocks.thinLogBop, i, ModBlocks.strippedThinLogBop, i);
            for (int i = 0; i < Constants.bopWoodTypes.length; i++)
                addLog(ModBlocks.thinLogFenceBop, i, ModBlocks.strippedThinLogFenceBop, i);
        }
        if (Loader.isModLoaded("Thaumcraft") && ModBlocks.thinLogThaumcraft != null
            && ModBlocks.strippedThinLogThaumcraft != null) {
            for (int i = 0; i < Constants.thaumcraftWoodTypes.length; i++)
                addLog(ModBlocks.thinLogThaumcraft, i, ModBlocks.strippedThinLogThaumcraft, i);
            for (int i = 0; i < Constants.thaumcraftWoodTypes.length; i++)
                addLog(ModBlocks.thinLogFenceThaumcraft, i, ModBlocks.strippedThinLogFenceThaumcraft, i);
        }
    }
}
