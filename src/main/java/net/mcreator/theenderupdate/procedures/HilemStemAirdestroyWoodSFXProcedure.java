package net.mcreator.theenderupdate.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.theenderupdate.init.TheEnderUpdateModBlocks;
import net.mcreator.theenderupdate.TheEnderUpdateMod;

public class HilemStemAirdestroyWoodSFXProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.AIR) {
			TheEnderUpdateMod.queueServerWork(6, () -> {
				world.destroyBlock(BlockPos.containing(x, y, z), false);
				world.levelEvent(2001, BlockPos.containing(x, y, z), Block.getId(TheEnderUpdateModBlocks.HILEM_CAPSULE.get().defaultBlockState()));
			});
		}
	}
}