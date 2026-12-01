package com.jaquadro.minecraft.gardentrees.core;

import net.minecraft.block.Block;

import org.apache.logging.log4j.Level;

import com.jaquadro.minecraft.gardencore.Constants;
import com.jaquadro.minecraft.gardencore.util.UniqueMetaIdentifier;
import com.jaquadro.minecraft.gardentrees.GardenTrees;
import com.jaquadro.minecraft.gardentrees.block.*;
import com.jaquadro.minecraft.gardentrees.item.ItemGTSapling;
import com.jaquadro.minecraft.gardentrees.item.ItemIvy;
import com.jaquadro.minecraft.gardentrees.item.ItemThinLog;
import com.jaquadro.minecraft.gardentrees.item.ItemThinLogFence;

import cpw.mods.fml.common.FMLLog;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameData;
import cpw.mods.fml.common.registry.GameRegistry;

public class ModBlocks {

    public static BlockThinLog thinLog;
    public static BlockThinLogFence thinLogFence;
    public static BlockThinLog strippedThinLog;
    public static BlockThinLogFence strippedThinLogFence;
    public static BlockThinLog thinLogBop;
    public static BlockThinLogFence thinLogFenceBop;
    public static BlockThinLog strippedThinLogBop;
    public static BlockThinLogFence strippedThinLogFenceBop;
    public static BlockThinLog thinLogThaumcraft;
    public static BlockThinLogFence thinLogFenceThaumcraft;
    public static BlockThinLog strippedThinLogThaumcraft;
    public static BlockThinLogFence strippedThinLogFenceThaumcraft;
    public static BlockThinLog thinLogWitchery;
    public static BlockThinLogFence thinLogFenceWitchery;
    public static BlockFlowerLeaves flowerLeaves;
    public static BlockGTSapling sapling;
    public static BlockIvy ivy;
    public static BlockStrangePlant strangePlant;
    public static BlockCandelilla candelilla;

    /**
     * 注册顺序与上游保持一致。所有依赖联动模组的方块（其它模组的木头做的薄原木/围栏）都只在
     * 对应模组存在时才 new + register；模组缺席时字段保持 null，方块与物品都不会进游戏。
     */
    public void init() {
        thinLog = new BlockThinLog(Constants.woodTypes, "vanilla", false);
        thinLogFence = new BlockThinLogFence(Constants.woodTypes, "vanilla", false);

        flowerLeaves = new BlockFlowerLeaves(makeName("flowerLeaves"));
        sapling = new BlockGTSapling(makeName("sapling"));
        ivy = new BlockIvy(makeName("ivy"));
        strangePlant = new BlockStrangePlant(makeName("strangePlant"));
        candelilla = new BlockCandelilla(makeName("candelilla"));

        GameRegistry.registerBlock(sapling, ItemGTSapling.class, "sapling");

        GameRegistry.registerBlock(thinLog, ItemThinLog.class, "thin_log");
        if (Loader.isModLoaded("BiomesOPlenty")) {
            thinLogBop = new BlockThinLog(Constants.bopWoodTypes, "bop", false);
            GameRegistry.registerBlock(thinLogBop, ItemThinLog.class, "bop_thin_log");
        } else {
            skipIntegration("BiomesOPlenty", "thin logs");
        }
        if (Loader.isModLoaded("Thaumcraft")) {
            thinLogThaumcraft = new BlockThinLog(Constants.thaumcraftWoodTypes, "thaumcraft", false);
            GameRegistry.registerBlock(thinLogThaumcraft, ItemThinLog.class, "thaumcraft_thin_log");
        } else {
            skipIntegration("Thaumcraft", "thin logs");
        }
        if (Loader.isModLoaded("witchery")) {
            thinLogWitchery = new BlockThinLog(Constants.witcheryWoodTypes, "witchery", false);
            GameRegistry.registerBlock(thinLogWitchery, ItemThinLog.class, "witchery_thin_log");
        } else {
            skipIntegration("witchery", "thin logs");
        }

        GameRegistry.registerBlock(thinLogFence, ItemThinLogFence.class, "thin_log_fence");
        if (Loader.isModLoaded("BiomesOPlenty")) {
            thinLogFenceBop = new BlockThinLogFence(Constants.bopWoodTypes, "bop", false);
            GameRegistry.registerBlock(thinLogFenceBop, ItemThinLogFence.class, "bop_thin_log_fence");
        } else {
            skipIntegration("BiomesOPlenty", "thin log fences");
        }
        if (Loader.isModLoaded("Thaumcraft")) {
            thinLogFenceThaumcraft = new BlockThinLogFence(Constants.thaumcraftWoodTypes, "thaumcraft", false);
            GameRegistry.registerBlock(thinLogFenceThaumcraft, ItemThinLogFence.class, "thaumcraft_thin_log_fence");
        } else {
            skipIntegration("Thaumcraft", "thin log fences");
        }
        if (Loader.isModLoaded("witchery")) {
            thinLogFenceWitchery = new BlockThinLogFence(Constants.witcheryWoodTypes, "witchery", false);
            GameRegistry.registerBlock(thinLogFenceWitchery, ItemThinLogFence.class, "witchery_thin_log_fence");
        } else {
            skipIntegration("witchery", "thin log fences");
        }

        // 去皮（stripped）薄原木是 Et Futurum 的内容：没装 EF 时整组都不存在。
        // 装了 EF 也不代表每个联动模组都有去皮贴图（比如 Thaumcraft 就没有 stripped_greatwood_log），
        // 贴图缺失时注册出来的方块在游戏里就是紫黑格子 —— 所以先探测贴图，缺了就整组跳过。
        if (Loader.isModLoaded("etfuturum")) {
            boolean strippedVanilla = hasStrippedTextures("vanilla", Constants.woodTypes2);
            boolean strippedBop = Loader.isModLoaded("BiomesOPlenty")
                && hasStrippedTextures("bop", Constants.bopWoodTypes);
            boolean strippedThaumcraft = Loader.isModLoaded("Thaumcraft")
                && hasStrippedTextures("thaumcraft", Constants.thaumcraftWoodTypes);

            if (strippedVanilla) {
                strippedThinLog = new BlockThinLog(Constants.woodTypes2, "vanilla", true);
                GameRegistry.registerBlock(strippedThinLog, ItemThinLog.class, "thin_log_stripped");
                strippedThinLogFence = new BlockThinLogFence(Constants.woodTypes2, "vanilla", true);
                GameRegistry.registerBlock(strippedThinLogFence, ItemThinLogFence.class, "thin_log_fence_stripped");
            } else {
                skipStripped("vanilla", Constants.woodTypes2);
            }

            if (strippedBop) {
                strippedThinLogBop = new BlockThinLog(Constants.bopWoodTypes, "bop", true);
                GameRegistry.registerBlock(strippedThinLogBop, ItemThinLog.class, "bop_thin_log_stripped");
                strippedThinLogFenceBop = new BlockThinLogFence(Constants.bopWoodTypes, "bop", true);
                GameRegistry
                    .registerBlock(strippedThinLogFenceBop, ItemThinLogFence.class, "bop_thin_log_fence_stripped");
            } else if (Loader.isModLoaded("BiomesOPlenty")) {
                skipStripped("bop", Constants.bopWoodTypes);
            }

            if (strippedThaumcraft) {
                strippedThinLogThaumcraft = new BlockThinLog(Constants.thaumcraftWoodTypes, "thaumcraft", true);
                GameRegistry
                    .registerBlock(strippedThinLogThaumcraft, ItemThinLog.class, "thaumcraft_thin_log_stripped");
                strippedThinLogFenceThaumcraft = new BlockThinLogFence(
                    Constants.thaumcraftWoodTypes,
                    "thaumcraft",
                    true);
                GameRegistry.registerBlock(
                    strippedThinLogFenceThaumcraft,
                    ItemThinLogFence.class,
                    "thaumcraft_thin_log_fence_stripped");
            } else if (Loader.isModLoaded("Thaumcraft")) {
                skipStripped("thaumcraft", Constants.thaumcraftWoodTypes);
            }
        } else {
            skipIntegration("etfuturum", "stripped thin logs and fences");
        }

        // GameRegistry.registerBlock(flowerLeaves, "flower_leaves");
        GameRegistry.registerBlock(ivy, ItemIvy.class, "ivy");
        GameRegistry.registerBlock(strangePlant, "strange_plant");
        GameRegistry.registerBlock(candelilla, "candelilla_bush");

        // GameRegistry.registerTileEntity(TileEntityWoodProxy.class, ModBlocks.getQualifiedName(thinLog));
    }

    /**
     * 探测某个模组是否真的提供了这一组木头的去皮原木贴图（BlockThinLog 会去要
     * {@code <domain>:stripped_<wood>_log} 与 {@code ..._log_top}）。全部存在才返回 true。
     *
     * 用 classpath 资源探测而不是看 EF 的 StrippedLogRegistry：那个表要到 EF 的 postInit 才填，
     * 而方块注册在 preInit，查了必然是空的。classpath 探测双端结果一致，不会造成端间注册表错位。
     */
    private static boolean hasStrippedTextures(String mod, String[] woods) {
        String domain = textureDomain(mod);
        for (String wood : woods) {
            String base = "stripped_" + wood + "_log";
            if (!hasTexture(domain, base) || !hasTexture(domain, base + "_top")) return false;
        }
        return true;
    }

    private static void skipStripped(String mod, String[] woods) {
        String domain = textureDomain(mod);
        for (String wood : woods) {
            String base = "stripped_" + wood + "_log";
            if (!hasTexture(domain, base)) {
                FMLLog.log(
                    GardenTrees.MOD_ID,
                    Level.INFO,
                    "Texture %s:%s not found, skipping Garden Trees stripped thin logs",
                    domain,
                    base);
                return;
            }
        }
        FMLLog.log(
            GardenTrees.MOD_ID,
            Level.INFO,
            "No stripped log textures for %s, skipping Garden Trees stripped thin logs",
            mod);
    }

    private static String textureDomain(String mod) {
        if ("vanilla".equals(mod)) return "minecraft";
        if ("bop".equals(mod)) return "biomesoplenty";
        return mod;
    }

    private static boolean hasTexture(String domain, String name) {
        return ModBlocks.class.getResource("/assets/" + domain + "/textures/blocks/" + name + ".png") != null;
    }

    private static void skipIntegration(String modId, String what) {
        FMLLog.log(GardenTrees.MOD_ID, Level.INFO, "Mod %s not installed, skipping Garden Trees %s", modId, what);
    }

    public static String makeName(String name) {
        return GardenTrees.MOD_ID.toLowerCase() + "." + name;
    }

    public static Block get(String name) {
        return GameRegistry.findBlock(GardenTrees.MOD_ID, name);
    }

    public static String getQualifiedName(Block block) {
        return GameData.getBlockRegistry()
            .getNameForObject(block);
    }

    public static UniqueMetaIdentifier getUniqueMetaID(Block block, int meta) {
        String name = GameData.getBlockRegistry()
            .getNameForObject(block);
        if (name == null) {
            FMLLog.log(GardenTrees.MOD_ID, Level.WARN, "Tried to make a UniqueMetaIdentifier from an invalid block");
            return null;
        }

        return new UniqueMetaIdentifier(name, meta);
    }
}
