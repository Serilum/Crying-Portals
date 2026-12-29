package com.serilum.cryingportals.util;

import com.serilum.cryingportals.data.Constants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CryingObsidianBlock;
import net.minecraft.world.level.block.state.BlockState;

public class Util {
	public static boolean isCryingPortalFrame(BlockState blockState) {
		return blockState.getBlock() instanceof CryingObsidianBlock || blockState.is(Constants.PORTAL_FRAME);
	}

	public static boolean isNextToCryingPortalFrame(Level level, BlockPos blockPos) {
		for (Direction direction : Direction.values()) {
			if (isCryingPortalFrame(level.getBlockState(blockPos.relative(direction)))) {
				return true;
			}
		}

		return false;
	}

	public static Direction.Axis getPreferredPortalAxis(Level level, Direction direction) {
		if (direction.getAxis().isHorizontal()) {
			return direction.getCounterClockWise().getAxis();
		}

		return Direction.Plane.HORIZONTAL.getRandomAxis(level.getRandom());
	}
}
