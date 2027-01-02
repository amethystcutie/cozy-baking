package gay.amethyst.baking.blocks

import gay.amethyst.baking.blocks.entity.MixingBowlBlockEntity
import gay.amethyst.baking.items.ModItems
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.EntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.shapes.BooleanOp
import net.minecraft.world.phys.shapes.CollisionContext
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape


class MixingBowlBlock(properties: Properties) : Block(properties), EntityBlock {
	override fun newBlockEntity(
		pos: BlockPos, state: BlockState
	): BlockEntity = MixingBowlBlockEntity(pos, state)

	override fun getShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape =
		makeShape()

	fun makeShape(): VoxelShape {
		var shape = Shapes.empty()
		shape = Shapes.join(shape, Shapes.box(0.1875, 0.0, 0.1875, 0.8125, 0.125, 0.8125), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.125, 0.125, 0.8125, 0.875, 0.625, 0.875), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.125, 0.125, 0.125, 0.875, 0.625, 0.1875), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.8125, 0.125, 0.1875, 0.875, 0.625, 0.8125), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.125, 0.125, 0.1875, 0.1875, 0.625, 0.8125), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.0625, 0.625, 0.1875, 0.1875, 0.6875, 0.8125), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.8125, 0.625, 0.1875, 0.9375, 0.6875, 0.8125), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.0625, 0.625, 0.8125, 0.9375, 0.6875, 0.9375), BooleanOp.OR)
		shape = Shapes.join(shape, Shapes.box(0.0625, 0.625, 0.0625, 0.9375, 0.6875, 0.1875), BooleanOp.OR)

		return shape
	}

	override fun useItemOn(
		stack: ItemStack,
		state: BlockState,
		level: Level,
		pos: BlockPos,
		player: Player,
		hand: InteractionHand,
		hitResult: BlockHitResult
	): InteractionResult {
		if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS

		val bowl = level.getBlockEntity(pos) as MixingBowlBlockEntity

		if (stack.isEmpty) {
			if (level.isClientSide) {
				return if (!bowl.isEmpty) InteractionResult.SUCCESS else InteractionResult.PASS
			} else {
				val removed = if (player.isCrouching) bowl.removeLastStack()
				else bowl.removeLastStack(1)
				if (!removed.isEmpty) {
					player.addItem(removed)
					return InteractionResult.SUCCESS
				}
				return InteractionResult.PASS
			}
		} else {
			if (level.isClientSide) {
				return InteractionResult.SUCCESS
			}
			return if (stack.`is`(ModItems.SPOON)) {
				if (bowl.craft(level as ServerLevel)) InteractionResult.SUCCESS
				else InteractionResult.FAIL
			} else if (bowl.addItem(stack.split(1))) InteractionResult.SUCCESS
			else InteractionResult.FAIL
		}
	}
}