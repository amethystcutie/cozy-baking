package gay.amethyst.baking.blocks

import gay.amethyst.baking.blocks.entity.MillBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.EntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState

class MillBlock(props: BlockBehaviour.Properties) : Block(props), EntityBlock {
	override fun newBlockEntity(
		pos: BlockPos, state: BlockState
	): BlockEntity = MillBlockEntity(pos, state)

}