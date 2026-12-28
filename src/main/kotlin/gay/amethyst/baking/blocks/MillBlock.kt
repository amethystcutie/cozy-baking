package gay.amethyst.baking.blocks

import gay.amethyst.baking.blocks.entity.MillBlockEntity
import gay.amethyst.baking.util.rotateY
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.item.context.BlockPlaceContext
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.EntityBlock
import net.minecraft.world.level.block.HorizontalDirectionalBlock
import net.minecraft.world.level.block.RenderShape
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.phys.shapes.BooleanOp
import net.minecraft.world.phys.shapes.CollisionContext
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape


class MillBlock(props: Properties) : HorizontalDirectionalBlock(props), EntityBlock {
	init {
		registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH))
	}

	override fun newBlockEntity(
		pos: BlockPos, state: BlockState
	): BlockEntity = MillBlockEntity(pos, state)

	override fun createBlockStateDefinition(builder: StateDefinition.Builder<Block, BlockState>) {
		builder.add(FACING)
	}

	override fun getStateForPlacement(context: BlockPlaceContext): BlockState =
		defaultBlockState().setValue(FACING, context.horizontalDirection.opposite)

	override fun getShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape =
		makeShape().rotateY(state.getValue(FACING))

	fun makeShape(): VoxelShape {
		var shape = Shapes.empty()
		shape = Shapes.join(shape, Shapes.box(-1.0, 0.0, 0.0, 1.0, 0.25, 1.0), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.1875, 1.5, 0.1875, 0.8125, 2.5, 0.8125), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.0625, 1.3125, 0.0625, 0.9375, 1.5, 0.9375), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.125, 0.25, 0.125, 0.875, 1.3125, 0.875), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(-0.875, 0.25, 0.125, -0.125, 0.375, 0.875), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(-0.875, 0.375, 0.75, -0.125, 0.625, 0.875), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(-0.875, 0.375, 0.125, -0.125, 0.625, 0.25), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(-0.25, 0.375, 0.25, -0.125, 0.625, 0.75), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(-0.875, 0.375, 0.25, -0.75, 0.625, 0.75), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.40625, 2.09375, -0.0625, 0.59375, 2.28125, 0.25), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(-0.3125, 1.375, 0.0, 1.3125, 3.0, 0.125), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(-0.5093749999999999, 1.1875, 0.375, 0.1875, 1.65, 0.625), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.8125, 1.55625, 0.25, 1.225, 2.38125, 0.75), BooleanOp.OR)

		return shape
	}

}