package gay.amethyst.baking.recipe.custom

import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.RecipeInput

data class BakingRecipeInput(val input: List<ItemStack>) : RecipeInput {
	override fun getItem(index: Int) = input.getOrElse(index) { ItemStack.EMPTY }
	override fun size(): Int = input.size
}