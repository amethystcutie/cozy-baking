package gay.amethyst.baking.recipe.custom

import com.mojang.serialization.codecs.RecordCodecBuilder
import gay.amethyst.baking.recipe.ModRecipes
import gay.amethyst.baking.recipe.SizedIngredient
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.world.item.ItemStackTemplate
import net.minecraft.world.item.crafting.Ingredient
import net.minecraft.world.item.crafting.PlacementInfo
import net.minecraft.world.item.crafting.Recipe
import net.minecraft.world.item.crafting.RecipeBookCategories
import net.minecraft.world.level.Level

data class BakingRecipe(val ingredients: List<SizedIngredient>, val output: ItemStackTemplate) : Recipe<BakingRecipeInput> {

	companion object {
		val CODEC = RecordCodecBuilder.mapCodec { instance ->
			instance.group(
				SizedIngredient.CODEC.listOf()
					.fieldOf("ingredients")
					.forGetter(BakingRecipe::ingredients),
				ItemStackTemplate.CODEC
					.fieldOf("yield")
					.forGetter(BakingRecipe::output)
			).apply(instance, ::BakingRecipe)
		}

		val STREAM_CODEC = StreamCodec.composite(
			SizedIngredient.STREAM_CODEC.apply(ByteBufCodecs.list()),
			BakingRecipe::ingredients,
			ItemStackTemplate.STREAM_CODEC,
			BakingRecipe::output,
			::BakingRecipe
		)
	}



	override fun matches(
		input: BakingRecipeInput, level: Level
	): Boolean {
		if (level.isClientSide) return false

		val remaining = (0 until input.size())
			.map { input.getItem(it) }
			.filter { !it.isEmpty }
			.map { it.copy() }
			.toMutableList()

		return ingredients.all { req ->
			var needed = req.count
			for (stack in remaining) {
				if (stack.isEmpty) continue
				if (req.test(stack)) {
					val take = minOf(stack.count, needed)
					stack.shrink(take)
					needed -= take
					if (needed <= 0) break
				}
			}
			needed <= 0
		}
	}

	override fun assemble(input: BakingRecipeInput) = output.create().copy()

	override fun showNotification() = true

	override fun group() = "Baking"

	override fun getSerializer() = ModRecipes.BAKING.serializer

	override fun getType() = ModRecipes.BAKING.type

	override fun placementInfo() = PlacementInfo.NOT_PLACEABLE

	override fun recipeBookCategory() = RecipeBookCategories.CRAFTING_MISC
}