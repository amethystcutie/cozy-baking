package gay.amethyst.baking.items

import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.ItemStackTemplate

class CraftingToolItem(props: Properties) : Item(props) {
	override fun getCraftingRemainder(stack: ItemStack): ItemStackTemplate? {
		if (stack.maxDamage <= 0) return null
		if (stack.damageValue + 1 >= stack.maxDamage) return null
		return ItemStackTemplate.fromNonEmptyStack(stack.copy().also { it.damageValue++ })
	}
}