package gay.amethyst.baking.recipe

import com.mojang.datafixers.util.Either
import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.Ingredient

data class SizedIngredient(
	val ingredient: Ingredient, val count: Int = 1
) {
	fun test(input: ItemStack): Boolean = ingredient.test(input) && input.count >= count

	companion object {
		val OBJECT_CODEC = RecordCodecBuilder.create { instance ->
			instance.group(
				Ingredient.CODEC.fieldOf("id").forGetter(SizedIngredient::ingredient),
				Codec.INT.optionalFieldOf("count", 1).forGetter(SizedIngredient::count)
			).apply(instance, ::SizedIngredient)
		}

		val CODEC = Codec.either(Ingredient.CODEC, OBJECT_CODEC)
			.xmap({ either -> either.map({ SizedIngredient(it, 1) }, { it }) }, { entry ->
				if (entry.count == 1) Either.left(entry.ingredient)
				else Either.right(entry)
			})

		val STREAM_CODEC = StreamCodec.composite(
			Ingredient.CONTENTS_STREAM_CODEC,
			SizedIngredient::ingredient,
			ByteBufCodecs.VAR_INT,
			SizedIngredient::count,
			::SizedIngredient
		)
	}
}
