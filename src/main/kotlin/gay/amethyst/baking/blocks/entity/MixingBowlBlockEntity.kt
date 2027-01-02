package gay.amethyst.baking.blocks.entity

import gay.amethyst.baking.util.entity.InventoryHelper
import net.minecraft.core.BlockPos
import net.minecraft.core.NonNullList
import net.minecraft.world.Container
import net.minecraft.world.ContainerHelper
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.storage.ValueInput
import net.minecraft.world.level.storage.ValueOutput

class MixingBowlBlockEntity(pos: BlockPos, state: BlockState) : BlockEntity(ModBlockEntities.MIXING_BOWL, pos, state),
	InventoryHelper {

	override val items: NonNullList<ItemStack> = create(9)

	override fun stillValid(player: Player): Boolean = Container.stillValidBlockEntity(this, player)

	override fun saveAdditional(output: ValueOutput) {
		super.saveAdditional(output)
		ContainerHelper.saveAllItems(output, items)
	}

	override fun loadAdditional(input: ValueInput) {
		super.loadAdditional(input)
		ContainerHelper.loadAllItems(input, items)
	}


}