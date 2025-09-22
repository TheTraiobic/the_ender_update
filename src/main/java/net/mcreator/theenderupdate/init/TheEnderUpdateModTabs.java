/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.theenderupdate.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.theenderupdate.TheEnderUpdateMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TheEnderUpdateModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TheEnderUpdateMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(TheEnderUpdateModBlocks.SHULKER_LANTERN.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.END_ROD_BLOCK.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
			tabData.accept(TheEnderUpdateModBlocks.SHULKER_LANTERN.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
			tabData.accept(TheEnderUpdateModItems.HILEM_FRUIT.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(TheEnderUpdateModItems.POPPED_HILEM_FRUIT.get());
			tabData.accept(TheEnderUpdateModItems.END_OPAL.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			tabData.accept(TheEnderUpdateModBlocks.SMOOTH_END_STONE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.SMOOTH_END_STONE_STAIRS.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.SMOOTH_END_STONE_SLAB.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.SMOOTH_END_STONE_WALL.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.END_STONE_PILLAR.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.END_ROD_BLOCK.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.OAK_WOOD_TILES.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.SPRUCE_WOOD_TILES.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.BIRCH_WOOD_TILES.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.JUNGLE_WOOD_TILES.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.ACACIA_WOOD_TILES.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.VOIDSTONE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_STAIRS.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_SLAB.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_WALL.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_PRESSURE_PLATE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BUTTON.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BRICKS.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BRICK_STAIRS.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BRICK_SLAB.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.POLISHED_VOIDSTONE_BRICK_WALL.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.GREENSTONE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.GREENSTONE_TILES.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.TURQUR_BLOCK.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.TURQUR_PILLAR.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.TURQUR_STAIRS.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.TURQUR_SLAB.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_WOOD.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_PLANKS.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_STAIRS.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_SLAB.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_FENCE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_FENCE_GATE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_BUTTON.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_PRESSURE_PLATE.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(TheEnderUpdateModBlocks.SMOOTH_END_STONE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.END_OPAL_ORE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.WILDS_GRASS_BLOCK.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.WILDS_LEAVES.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.VOIDSTONE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.GREENSTONE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.CHORUS_ROOTS.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.END_STONE_PLANT.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.HILEM_STEM.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.HILEM_CAPSULE.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.HILEM_FLOWER.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_LOG.get().asItem());
			tabData.accept(TheEnderUpdateModBlocks.PUCE_WOOD.get().asItem());
		}
	}
}