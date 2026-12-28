package gay.amethyst.baking.blocks.entity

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
	Container {
	private val items = NonNullList.withSize(9, ItemStack.EMPTY)
	override fun getContainerSize(): Int = items.size

	override fun isEmpty(): Boolean = items.all { it.isEmpty }

	override fun getItem(slot: Int): ItemStack = items[slot]

	override fun removeItem(slot: Int, count: Int): ItemStack =
		ContainerHelper.removeItem(items, slot, count).also { if (!it.isEmpty) setChanged() }

	override fun removeItemNoUpdate(slot: Int): ItemStack = ContainerHelper.takeItem(items, slot)

	override fun setItem(slot: Int, stack: ItemStack) {
		items[slot] = stack
		if (stack.count > maxStackSize) stack.count = maxStackSize
		setChanged()
	}

	override fun stillValid(player: Player): Boolean = Container.stillValidBlockEntity(this, player)

	override fun clearContent() {
		items.clear()
		setChanged()
	}

	override fun saveAdditional(output: ValueOutput) {
		super.saveAdditional(output)
		ContainerHelper.saveAllItems(output, items)
	}

	override fun loadAdditional(input: ValueInput) {
		super.loadAdditional(input)
		ContainerHelper.loadAllItems(input, items)
	}

	private fun isAllowedIngredient(stack: ItemStack): Boolean = !stack.isEmpty && !stack.isDamageableItem

	fun addOneItem(stack: ItemStack): Boolean {
		if (!isAllowedIngredient(stack)) return false

		val existingIndex = items.indexOfFirst {
			!it.isEmpty && ItemStack.isSameItemSameComponents(
				it,
				stack
			) && it.count < it.maxStackSize && it.count < maxStackSize
		}

		if (existingIndex != -1) {
			val target = items[existingIndex]
			for (i in existingIndex until items.lastIndex) {
				items[i] = items[i + 1]
			}
			items[items.lastIndex] = target
			target.grow(1)
			stack.shrink(1)
			setChanged()
			return true
		}

		val nonEmptyCount = items.count { !it.isEmpty }
		if (nonEmptyCount >= items.size) return false

		compactSlots()
		val emptyIndex = items.indexOfFirst { it.isEmpty }
		if (emptyIndex == -1) return false

		items[emptyIndex] = stack.split(1)
		setChanged()
		return true
	}

	fun removeLastItem(): ItemStack {
		compactSlots()
		val lastIndex = items.indexOfLast { !it.isEmpty }
		if (lastIndex == -1) return ItemStack.EMPTY

		val stack = items[lastIndex]
		val one = stack.split(1)
		if (stack.isEmpty) {
			items[lastIndex] = ItemStack.EMPTY
		}
		setChanged()
		return one
	}

	private fun compactSlots() {
		val nonEmpty = items.filter { !it.isEmpty }
		for (i in items.indices) {
			items[i] = if (i < nonEmpty.size) nonEmpty[i] else ItemStack.EMPTY
		}
	}
}