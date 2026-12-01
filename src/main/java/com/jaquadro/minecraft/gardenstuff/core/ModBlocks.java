package com.jaquadro.minecraft.gardenstuff.core;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCompressed;
import net.minecraft.block.material.MapColor;
import net.minecraftforge.oredict.OreDictionary;

import org.apache.logging.log4j.Level;

import com.jaquadro.minecraft.gardencore.core.ModCreativeTabs;
import com.jaquadro.minecraft.gardenstuff.GardenStuff;
import com.jaquadro.minecraft.gardenstuff.block.*;
import com.jaquadro.minecraft.gardenstuff.block.tile.*;
import com.jaquadro.minecraft.gardenstuff.item.*;

import cpw.mods.fml.common.FMLLog;
import cpw.mods.fml.common.registry.GameData;
import cpw.mods.fml.common.registry.GameRegistry;

public class ModBlocks {

    public static BlockHeavyChain heavyChain;
    public static BlockLightChain lightChain;
    public static BlockLargeMountingPlate largeMountingPlate;
    public static BlockLatticeMetal latticeMetal;
    public static BlockLatticeWood latticeWood;
    public static BlockRootCover rootCover;
    public static BlockLantern lantern;
    public static Block metalBlock;
    public static BlockStoneType stoneBlock;
    public static BlockFence fence;
    public static BlockBloomeryFurnace bloomeryFurnace;
    public static BlockMossBrick mossBrick;
    public static BlockCandelabra candelabra;
    public static BlockHoop hoop;

    public void init() {
        heavyChain = new BlockHeavyChain(makeName("heavyChain"));
        lightChain = new BlockLightChain(makeName("lightChain"));
        largeMountingPlate = new BlockLargeMountingPlate(makeName("largeMountingPlate"));
        latticeMetal = new BlockLatticeMetal(makeName("latticeMetal"));
        latticeWood = new BlockLatticeWood(makeName("latticeWood"));
        rootCover = new BlockRootCover(makeName("rootCover"));
        lantern = new BlockLantern(makeName("lantern"));
        metalBlock = new BlockCompressed(MapColor.blackColor).setBlockName(makeName("metalBlock"))
            .setCreativeTab(ModCreativeTabs.tabGardenCore)
            .setBlockTextureName(GardenStuff.MOD_ID + ":wrought_iron_block")
            .setHardness(5.0F)
            .setResistance(10.0F)
            .setStepSound(Block.soundTypeMetal);
        stoneBlock = isCharcoalBlockEnabled() ? new BlockStoneType(makeName("stoneBlock")) : null;
        fence = new BlockFence(makeName("fence"));
        bloomeryFurnace = new BlockBloomeryFurnace(makeName("bloomeryFurnace"));
        mossBrick = new BlockMossBrick(makeName("mossBrick"));
        candelabra = new BlockCandelabra(makeName("candelabra"));
        hoop = new BlockHoop(makeName("hoop"));

        GameRegistry.registerBlock(heavyChain, ItemHeavyChain.class, "heavy_chain");
        GameRegistry.registerBlock(lightChain, ItemLightChain.class, "light_chain");
        GameRegistry.registerBlock(latticeMetal, ItemLatticeMetal.class, "lattice");
        GameRegistry.registerBlock(latticeWood, ItemLatticeWood.class, "lattice_wood");
        GameRegistry.registerBlock(rootCover, "root_cover");
        GameRegistry.registerBlock(lantern, ItemLantern.class, "lantern");
        GameRegistry.registerBlock(metalBlock, "metal_block");
        if (stoneBlock != null) {
            GameRegistry.registerBlock(stoneBlock, "stone_block");
        } else {
            FMLLog.log(GardenStuff.MOD_ID, Level.INFO, "enableCharcoalBlock=false, skipping Block of Charcoal");
        }
        GameRegistry.registerBlock(fence, ItemFence.class, "fence");
        GameRegistry.registerBlock(bloomeryFurnace, "bloomery_furnace");
        GameRegistry.registerBlock(mossBrick, ItemMossBrick.class, "moss_brick");
        GameRegistry.registerBlock(candelabra, ItemCandelabra.class, "candelabra");
        GameRegistry.registerBlock(hoop, "hoop");
        // GameRegistry.registerBlock(largeMountingPlate, "large_mounting_plate");

        GameRegistry.registerTileEntity(TileEntityLatticeMetal.class, ModBlocks.getQualifiedName(latticeMetal));
        GameRegistry.registerTileEntity(TileEntityLatticeWood.class, ModBlocks.getQualifiedName(latticeWood));
        GameRegistry.registerTileEntity(TileEntityLantern.class, ModBlocks.getQualifiedName(lantern));
        GameRegistry.registerTileEntity(TileEntityBloomeryFurnace.class, ModBlocks.getQualifiedName(bloomeryFurnace));
        GameRegistry.registerTileEntity(TileEntityCandelabra.class, ModBlocks.getQualifiedName(candelabra));

        OreDictionary.registerOre("blockWroughtIron", metalBlock);

        if (stoneBlock != null) {
            OreDictionary.registerOre("blockCharcoal", stoneBlock);
            GameRegistry.registerFuelHandler(stoneBlock);
        }
    }

    /**
     * 木炭块（Block of Charcoal）可以被配置关掉：Et Futurum / Railcraft 之类的模组也会加木炭块，
     * 两边同时注册 {@code blockCharcoal} 会让合成和燃料行为打架。
     */
    private static boolean isCharcoalBlockEnabled() {
        return GardenStuff.config == null || GardenStuff.config.enableCharcoalBlock;
    }

    public static String makeName(String name) {
        return GardenStuff.MOD_ID.toLowerCase() + "." + name;
    }

    public static Block get(String name) {
        return GameRegistry.findBlock(GardenStuff.MOD_ID, name);
    }

    public static String getQualifiedName(Block block) {
        return GameData.getBlockRegistry()
            .getNameForObject(block);
    }
}
