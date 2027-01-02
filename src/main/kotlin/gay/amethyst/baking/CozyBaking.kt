package gay.amethyst.baking

import gay.amethyst.baking.blocks.ModBlocks
import gay.amethyst.baking.items.ModItems
import gay.amethyst.baking.recipe.ModRecipes
import gay.amethyst.baking.util.init
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization
import net.minecraft.resources.Identifier
import org.slf4j.LoggerFactory

object CozyBaking : ModInitializer {
	const val MOD_ID: String = "baking"

	val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		ModBlocks.init()
		ModItems.init()

		ModRecipes.init()
	}

	fun id(path: String): Identifier
		= Identifier.fromNamespaceAndPath(MOD_ID, path)
}
