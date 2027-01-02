package gay.amethyst.baking.client

import gay.amethyst.baking.client.data.ModEnglishLangProvider
import gay.amethyst.baking.client.data.ModModelProvider
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object CozyBakingClientDataGenerator : DataGeneratorEntrypoint {
	override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
		val pack = fabricDataGenerator.createPack()
		pack.addProvider(::ModEnglishLangProvider)
		pack.addProvider(::ModModelProvider)
	}
}