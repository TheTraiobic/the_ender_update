/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.theenderupdate.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.theenderupdate.item.PoppedHilemFruitItem;
import net.mcreator.theenderupdate.item.HilemFruitItem;
import net.mcreator.theenderupdate.item.EndOpalItem;
import net.mcreator.theenderupdate.TheEnderUpdateMod;

public class TheEnderUpdateModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, TheEnderUpdateMod.MODID);
	public static final RegistryObject<Item> SMOOTH_END_STONE = block(TheEnderUpdateModBlocks.SMOOTH_END_STONE);
	public static final RegistryObject<Item> SMOOTH_END_STONE_STAIRS = block(TheEnderUpdateModBlocks.SMOOTH_END_STONE_STAIRS);
	public static final RegistryObject<Item> SMOOTH_END_STONE_SLAB = block(TheEnderUpdateModBlocks.SMOOTH_END_STONE_SLAB);
	public static final RegistryObject<Item> SMOOTH_END_STONE_WALL = block(TheEnderUpdateModBlocks.SMOOTH_END_STONE_WALL);
	public static final RegistryObject<Item> SHULKER_LANTERN = block(TheEnderUpdateModBlocks.SHULKER_LANTERN);
	public static final RegistryObject<Item> END_STONE_PILLAR = block(TheEnderUpdateModBlocks.END_STONE_PILLAR);
	public static final RegistryObject<Item> END_ROD_BLOCK = block(TheEnderUpdateModBlocks.END_ROD_BLOCK);
	public static final RegistryObject<Item> SPRUCE_WOOD_TILES = block(TheEnderUpdateModBlocks.SPRUCE_WOOD_TILES);
	public static final RegistryObject<Item> OAK_WOOD_TILES = block(TheEnderUpdateModBlocks.OAK_WOOD_TILES);
	public static final RegistryObject<Item> BIRCH_WOOD_TILES = block(TheEnderUpdateModBlocks.BIRCH_WOOD_TILES);
	public static final RegistryObject<Item> JUNGLE_WOOD_TILES = block(TheEnderUpdateModBlocks.JUNGLE_WOOD_TILES);
	public static final RegistryObject<Item> ACACIA_WOOD_TILES = block(TheEnderUpdateModBlocks.ACACIA_WOOD_TILES);
	public static final RegistryObject<Item> VOIDSTONE = block(TheEnderUpdateModBlocks.VOIDSTONE);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE);
	public static final RegistryObject<Item> GREENSTONE = block(TheEnderUpdateModBlocks.GREENSTONE);
	public static final RegistryObject<Item> GREENSTONE_TILES = block(TheEnderUpdateModBlocks.GREENSTONE_TILES);
	public static final RegistryObject<Item> CHORUS_ROOTS = block(TheEnderUpdateModBlocks.CHORUS_ROOTS);
	public static final RegistryObject<Item> END_STONE_PLANT = block(TheEnderUpdateModBlocks.END_STONE_PLANT);
	public static final RegistryObject<Item> TURQUR_BLOCK = block(TheEnderUpdateModBlocks.TURQUR_BLOCK);
	public static final RegistryObject<Item> TURQUR_PILLAR = block(TheEnderUpdateModBlocks.TURQUR_PILLAR);
	public static final RegistryObject<Item> TURQUR_STAIRS = block(TheEnderUpdateModBlocks.TURQUR_STAIRS);
	public static final RegistryObject<Item> TURQUR_SLAB = block(TheEnderUpdateModBlocks.TURQUR_SLAB);
	public static final RegistryObject<Item> HILEM_FRUIT = REGISTRY.register("hilem_fruit", () -> new HilemFruitItem());
	public static final RegistryObject<Item> HILEM_FLOWER = block(TheEnderUpdateModBlocks.HILEM_FLOWER);
	public static final RegistryObject<Item> WILDS_GRASS_BLOCK = block(TheEnderUpdateModBlocks.WILDS_GRASS_BLOCK);
	public static final RegistryObject<Item> WILDS_LEAVES = block(TheEnderUpdateModBlocks.WILDS_LEAVES);
	public static final RegistryObject<Item> POPPED_HILEM_FRUIT = REGISTRY.register("popped_hilem_fruit", () -> new PoppedHilemFruitItem());
	public static final RegistryObject<Item> END_OPAL = REGISTRY.register("end_opal", () -> new EndOpalItem());
	public static final RegistryObject<Item> HILEM_STEM = block(TheEnderUpdateModBlocks.HILEM_STEM);
	public static final RegistryObject<Item> HILEM_CAPSULE = block(TheEnderUpdateModBlocks.HILEM_CAPSULE);
	public static final RegistryObject<Item> END_OPAL_ORE = block(TheEnderUpdateModBlocks.END_OPAL_ORE);
	public static final RegistryObject<Item> PUCE_WOOD = block(TheEnderUpdateModBlocks.PUCE_WOOD);
	public static final RegistryObject<Item> PUCE_PLANKS = block(TheEnderUpdateModBlocks.PUCE_PLANKS);
	public static final RegistryObject<Item> PUCE_STAIRS = block(TheEnderUpdateModBlocks.PUCE_STAIRS);
	public static final RegistryObject<Item> PUCE_SLAB = block(TheEnderUpdateModBlocks.PUCE_SLAB);
	public static final RegistryObject<Item> PUCE_FENCE = block(TheEnderUpdateModBlocks.PUCE_FENCE);
	public static final RegistryObject<Item> PUCE_FENCE_GATE = block(TheEnderUpdateModBlocks.PUCE_FENCE_GATE);
	public static final RegistryObject<Item> PUCE_BUTTON = block(TheEnderUpdateModBlocks.PUCE_BUTTON);
	public static final RegistryObject<Item> PUCE_PRESSURE_PLATE = block(TheEnderUpdateModBlocks.PUCE_PRESSURE_PLATE);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_STAIRS = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_STAIRS);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_SLAB = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_SLAB);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_WALL = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_WALL);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_PRESSURE_PLATE = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_PRESSURE_PLATE);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_BUTTON = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BUTTON);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_BRICK_STAIRS = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BRICK_STAIRS);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_BRICK_SLAB = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BRICK_SLAB);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_BRICK_WALL = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BRICK_WALL);
	public static final RegistryObject<Item> POLISHED_VOIDSTONE_BRICKS = block(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BRICKS);
	public static final RegistryObject<Item> PUCE_LOG = block(TheEnderUpdateModBlocks.PUCE_LOG);

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return block(block, new Item.Properties());
	}

	private static RegistryObject<Item> block(RegistryObject<Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}