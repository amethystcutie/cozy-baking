package gay.amethyst.baking

import gay.amethyst.baking.blocks.ModBlocks
import gay.amethyst.baking.items.ModItems
import net.fabricmc.api.ModInitializer
import net.minecraft.resources.Identifier
import org.slf4j.LoggerFactory

object CozyBaking : ModInitializer {
	const val MOD_ID: String = "baking"

	val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		ModBlocks.init()
		ModItems.init()

	}

	fun id(path: String): Identifier
		= Identifier.fromNamespaceAndPath(MOD_ID, path)
}
