/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.theenderupdate.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.theenderupdate.block.WildsLeavesBlock;
import net.mcreator.theenderupdate.block.WildsGrassBlockBlock;
import net.mcreator.theenderupdate.block.VoidstoneBlock;
import net.mcreator.theenderupdate.block.TurqurStairsBlock;
import net.mcreator.theenderupdate.block.TurqurSlabBlock;
import net.mcreator.theenderupdate.block.TurqurPillarBlock;
import net.mcreator.theenderupdate.block.TurqurBlockBlock;
import net.mcreator.theenderupdate.block.SpruceWoodTilesBlock;
import net.mcreator.theenderupdate.block.SmoothEndStoneWallBlock;
import net.mcreator.theenderupdate.block.SmoothEndStoneStairsBlock;
import net.mcreator.theenderupdate.block.SmoothEndStoneSlabBlock;
import net.mcreator.theenderupdate.block.SmoothEndStoneBlock;
import net.mcreator.theenderupdate.block.ShulkerLanternOnBlock;
import net.mcreator.theenderupdate.block.ShulkerLanternBlock;
import net.mcreator.theenderupdate.block.PuceWoodBlock;
import net.mcreator.theenderupdate.block.PuceStairsBlock;
import net.mcreator.theenderupdate.block.PuceSlabBlock;
import net.mcreator.theenderupdate.block.PucePressurePlateBlock;
import net.mcreator.theenderupdate.block.PucePlanksBlock;
import net.mcreator.theenderupdate.block.PuceLogBlock;
import net.mcreator.theenderupdate.block.PuceFenceGateBlock;
import net.mcreator.theenderupdate.block.PuceFenceBlock;
import net.mcreator.theenderupdate.block.PuceButtonBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneWallBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneStairsBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneSlabBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstonePressurePlateBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneButtonBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneBricksBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneBrickWallBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneBrickStairsBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneBrickSlabBlock;
import net.mcreator.theenderupdate.block.PolishedVoidstoneBlock;
import net.mcreator.theenderupdate.block.OakWoodTilesBlock;
import net.mcreator.theenderupdate.block.JungleWoodTilesBlock;
import net.mcreator.theenderupdate.block.HilemStemBrokenBlock;
import net.mcreator.theenderupdate.block.HilemStemBlock;
import net.mcreator.theenderupdate.block.HilemFlowerBlock;
import net.mcreator.theenderupdate.block.HilemCapsuleBlock;
import net.mcreator.theenderupdate.block.GreenstoneTilesBlock;
import net.mcreator.theenderupdate.block.GreenstoneBlock;
import net.mcreator.theenderupdate.block.EndStonePlantBlock;
import net.mcreator.theenderupdate.block.EndStonePillarBlock;
import net.mcreator.theenderupdate.block.EndRodBlockBlock;
import net.mcreator.theenderupdate.block.EndOpalOreBlock;
import net.mcreator.theenderupdate.block.ChorusRootsBlock;
import net.mcreator.theenderupdate.block.BirchWoodTilesBlock;
import net.mcreator.theenderupdate.block.AcaciaWoodTilesBlock;
import net.mcreator.theenderupdate.TheEnderUpdateMod;

public class TheEnderUpdateModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, TheEnderUpdateMod.MODID);
	public static final RegistryObject<Block> SMOOTH_END_STONE = REGISTRY.register("smooth_end_stone", () -> new SmoothEndStoneBlock());
	public static final RegistryObject<Block> SMOOTH_END_STONE_STAIRS = REGISTRY.register("smooth_end_stone_stairs", () -> new SmoothEndStoneStairsBlock());
	public static final RegistryObject<Block> SMOOTH_END_STONE_SLAB = REGISTRY.register("smooth_end_stone_slab", () -> new SmoothEndStoneSlabBlock());
	public static final RegistryObject<Block> SMOOTH_END_STONE_WALL = REGISTRY.register("smooth_end_stone_wall", () -> new SmoothEndStoneWallBlock());
	public static final RegistryObject<Block> SHULKER_LANTERN = REGISTRY.register("shulker_lantern", () -> new ShulkerLanternBlock());
	public static final RegistryObject<Block> SHULKER_LANTERN_ON = REGISTRY.register("shulker_lantern_on", () -> new ShulkerLanternOnBlock());
	public static final RegistryObject<Block> END_STONE_PILLAR = REGISTRY.register("end_stone_pillar", () -> new EndStonePillarBlock());
	public static final RegistryObject<Block> END_ROD_BLOCK = REGISTRY.register("end_rod_block", () -> new EndRodBlockBlock());
	public static final RegistryObject<Block> SPRUCE_WOOD_TILES = REGISTRY.register("spruce_wood_tiles", () -> new SpruceWoodTilesBlock());
	public static final RegistryObject<Block> OAK_WOOD_TILES = REGISTRY.register("oak_wood_tiles", () -> new OakWoodTilesBlock());
	public static final RegistryObject<Block> BIRCH_WOOD_TILES = REGISTRY.register("birch_wood_tiles", () -> new BirchWoodTilesBlock());
	public static final RegistryObject<Block> JUNGLE_WOOD_TILES = REGISTRY.register("jungle_wood_tiles", () -> new JungleWoodTilesBlock());
	public static final RegistryObject<Block> ACACIA_WOOD_TILES = REGISTRY.register("acacia_wood_tiles", () -> new AcaciaWoodTilesBlock());
	public static final RegistryObject<Block> VOIDSTONE = REGISTRY.register("voidstone", () -> new VoidstoneBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE = REGISTRY.register("polished_voidstone", () -> new PolishedVoidstoneBlock());
	public static final RegistryObject<Block> GREENSTONE = REGISTRY.register("greenstone", () -> new GreenstoneBlock());
	public static final RegistryObject<Block> GREENSTONE_TILES = REGISTRY.register("greenstone_tiles", () -> new GreenstoneTilesBlock());
	public static final RegistryObject<Block> CHORUS_ROOTS = REGISTRY.register("chorus_roots", () -> new ChorusRootsBlock());
	public static final RegistryObject<Block> END_STONE_PLANT = REGISTRY.register("end_stone_plant", () -> new EndStonePlantBlock());
	public static final RegistryObject<Block> TURQUR_BLOCK = REGISTRY.register("turqur_block", () -> new TurqurBlockBlock());
	public static final RegistryObject<Block> TURQUR_PILLAR = REGISTRY.register("turqur_pillar", () -> new TurqurPillarBlock());
	public static final RegistryObject<Block> TURQUR_STAIRS = REGISTRY.register("turqur_stairs", () -> new TurqurStairsBlock());
	public static final RegistryObject<Block> TURQUR_SLAB = REGISTRY.register("turqur_slab", () -> new TurqurSlabBlock());
	public static final RegistryObject<Block> HILEM_FLOWER = REGISTRY.register("hilem_flower", () -> new HilemFlowerBlock());
	public static final RegistryObject<Block> WILDS_GRASS_BLOCK = REGISTRY.register("wilds_grass_block", () -> new WildsGrassBlockBlock());
	public static final RegistryObject<Block> WILDS_LEAVES = REGISTRY.register("wilds_leaves", () -> new WildsLeavesBlock());
	public static final RegistryObject<Block> HILEM_STEM = REGISTRY.register("hilem_stem", () -> new HilemStemBlock());
	public static final RegistryObject<Block> HILEM_CAPSULE = REGISTRY.register("hilem_capsule", () -> new HilemCapsuleBlock());
	public static final RegistryObject<Block> HILEM_STEM_BROKEN = REGISTRY.register("hilem_stem_broken", () -> new HilemStemBrokenBlock());
	public static final RegistryObject<Block> END_OPAL_ORE = REGISTRY.register("end_opal_ore", () -> new EndOpalOreBlock());
	public static final RegistryObject<Block> PUCE_WOOD = REGISTRY.register("puce_wood", () -> new PuceWoodBlock());
	public static final RegistryObject<Block> PUCE_PLANKS = REGISTRY.register("puce_planks", () -> new PucePlanksBlock());
	public static final RegistryObject<Block> PUCE_STAIRS = REGISTRY.register("puce_stairs", () -> new PuceStairsBlock());
	public static final RegistryObject<Block> PUCE_SLAB = REGISTRY.register("puce_slab", () -> new PuceSlabBlock());
	public static final RegistryObject<Block> PUCE_FENCE = REGISTRY.register("puce_fence", () -> new PuceFenceBlock());
	public static final RegistryObject<Block> PUCE_FENCE_GATE = REGISTRY.register("puce_fence_gate", () -> new PuceFenceGateBlock());
	public static final RegistryObject<Block> PUCE_BUTTON = REGISTRY.register("puce_button", () -> new PuceButtonBlock());
	public static final RegistryObject<Block> PUCE_PRESSURE_PLATE = REGISTRY.register("puce_pressure_plate", () -> new PucePressurePlateBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_STAIRS = REGISTRY.register("polished_voidstone_stairs", () -> new PolishedVoidstoneStairsBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_SLAB = REGISTRY.register("polished_voidstone_slab", () -> new PolishedVoidstoneSlabBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_WALL = REGISTRY.register("polished_voidstone_wall", () -> new PolishedVoidstoneWallBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_PRESSURE_PLATE = REGISTRY.register("polished_voidstone_pressure_plate", () -> new PolishedVoidstonePressurePlateBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_BUTTON = REGISTRY.register("polished_voidstone_button", () -> new PolishedVoidstoneButtonBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_BRICK_STAIRS = REGISTRY.register("polished_voidstone_brick_stairs", () -> new PolishedVoidstoneBrickStairsBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_BRICK_SLAB = REGISTRY.register("polished_voidstone_brick_slab", () -> new PolishedVoidstoneBrickSlabBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_BRICK_WALL = REGISTRY.register("polished_voidstone_brick_wall", () -> new PolishedVoidstoneBrickWallBlock());
	public static final RegistryObject<Block> POLISHED_VOIDSTONE_BRICKS = REGISTRY.register("polished_voidstone_bricks", () -> new PolishedVoidstoneBricksBlock());
	public static final RegistryObject<Block> PUCE_LOG = REGISTRY.register("puce_log", () -> new PuceLogBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}