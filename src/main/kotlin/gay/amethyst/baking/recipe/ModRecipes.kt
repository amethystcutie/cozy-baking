package gay.amethyst.baking.recipe

import com.mojang.serialization.MapCodec
import gay.amethyst.baking.CozyBaking
import gay.amethyst.baking.recipe.custom.BakingRecipe
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.world.item.crafting.Recipe
import net.minecraft.world.item.crafting.RecipeSerializer
import net.minecraft.world.item.crafting.RecipeType

object ModRecipes {
	val BAKING = register("baking", BakingRecipe.CODEC, BakingRecipe.STREAM_CODEC)

	fun <T : Recipe<*>> register(id: String, codec: MapCodec<T>, streamCodec: StreamCodec<RegistryFriendlyByteBuf, T>): RecipeEntry<T> {
		val serializer = Registry.register(
			BuiltInRegistries.RECIPE_SERIALIZER,
			CozyBaking.id(id),
			RecipeSerializer(codec, streamCodec)
		)

		val type = Registry.register(
			BuiltInRegistries.RECIPE_TYPE,
			CozyBaking.id(id),
			object : RecipeType<T> {}
		)

		RecipeSynchronization.synchronizeRecipeSerializer(serializer)

		return RecipeEntry(serializer, type)
	}

	data class RecipeEntry<T : Recipe<*>>(val serializer: RecipeSerializer<T>, val type: RecipeType<T>)
}