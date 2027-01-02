package gay.amethyst.baking.util.entity

import net.minecraft.core.NonNullList
import net.minecraft.world.Container
import net.minecraft.world.ContainerHelper
import net.minecraft.world.item.ItemStack
import kotlin.math.max
import kotlin.math.min

interface InventoryHelper : Container {
	val items: NonNullList<ItemStack>

	fun create(slots: Int) = NonNullList.withSize(slots, ItemStack.EMPTY)

	override fun getContainerSize() = items.size
	override fun isEmpty() = items.all { it.isEmpty }
	override fun getItem(slot: Int) = items[slot]
	override fun removeItem(slot: Int, count: Int) =
		ContainerHelper.removeItem(items, slot, count).also { if (it.isEmpty) setChanged() }
	override fun removeItemNoUpdate(slot: Int) = ContainerHelper.takeItem(items, slot)
	override fun setItem(slot: Int, stack: ItemStack) {
		items[slot] = stack
		if (stack.count > maxStackSize) stack.count = maxStackSize
		setChanged()
	}
	override fun clearContent() {
		items.clear()
		setChanged()
	}

	fun canHoldIllegalStacks() = false

	fun isAllowedItem(stack: ItemStack): Boolean = true

	fun addItem(stack: ItemStack): Boolean {
		if (stack.isEmpty || !isAllowedItem(stack)) return false

		var changed = false
		val maxStack = if (canHoldIllegalStacks()) maxStackSize else min(stack.maxStackSize, maxStackSize)

		while (!stack.isEmpty) {
			val existingIndex = items.indexOfFirst {
				ItemStack.isSameItemSameComponents(it, stack) && it.count < maxStack
			}

			if (existingIndex != -1) {
				val existing = items[existingIndex]

				val space = maxStack - existing.count

				val transfer = min(stack.count, space)

				existing.grow(transfer)
				stack.shrink(transfer)
				changed = true
			} else {
				val emptyIndex = items.indexOfFirst { it.isEmpty }
				if (emptyIndex == -1) break

				val transfer = min(stack.count, maxStack)
				items[emptyIndex] = stack.split(transfer)
				changed = true
			}
		}

		if (changed) setChanged()
		return changed
	}

	fun removeLastStack(count: Int? = null): ItemStack {
		val lastStackIndex = items.indexOfLast { !it.isEmpty }

		return if (lastStackIndex == -1) ItemStack.EMPTY
		else removeItem(lastStackIndex, count ?: items[lastStackIndex].count)
	}

//
//	fun addOneItem(stack: ItemStack): Boolean {
//		if (!isAllowedItem(stack)) return false
//
//		val existingIndex = items.indexOfFirst {
//			!it.isEmpty && ItemStack.isSameItemSameComponents(
//				it,
//				stack
//			) && it.count < it.maxStackSize && it.count < maxStackSize
//		}
//
//		if (existingIndex != -1) {
//			val target = items[existingIndex]
//			for (i in existingIndex until items.lastIndex) {
//				items[i] = items[i + 1]
//			}
//			items[items.lastIndex] = target
//			target.grow(1)
//			stack.shrink(1)
//			setChanged()
//			return true
//		}
//
//		val nonEmptyCount = items.count { !it.isEmpty }
//		if (nonEmptyCount >= items.size) return false
//
//		compactSlots()
//		val emptyIndex = items.indexOfFirst { it.isEmpty }
//		if (emptyIndex == -1) return false
//
//		items[emptyIndex] = stack.split(1)
//		setChanged()
//		return true
//	}
//
//	fun removeLastItem(): ItemStack {
//		compactSlots()
//		val lastIndex = items.indexOfLast { !it.isEmpty }
//		if (lastIndex == -1) return ItemStack.EMPTY
//
//		val stack = items[lastIndex]
//		val one = stack.split(1)
//		if (stack.isEmpty) {
//			items[lastIndex] = ItemStack.EMPTY
//		}
//		setChanged()
//		return one
//	}
//
//	fun compactSlots() {
//		val nonEmpty = items.filter { !it.isEmpty }
//		for (i in items.indices) {
//			items[i] = if (i < nonEmpty.size) nonEmpty[i] else ItemStack.EMPTY
//		}
//	}
}