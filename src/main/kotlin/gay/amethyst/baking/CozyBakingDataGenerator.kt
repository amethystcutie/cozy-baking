package gay.amethyst.baking

import gay.amethyst.baking.datagen.ModBlockLootTableProvider
import gay.amethyst.baking.datagen.ModBlockTagProvider
import gay.amethyst.baking.datagen.ModItemTagProvider
import gay.amethyst.baking.datagen.ModRegistryDataProvider
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator
import net.minecraft.core.RegistrySetBuilder

object CozyBakingDataGenerator : DataGeneratorEntrypoint {
	override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
		val pack = fabricDataGenerator.createPack()

		pack.addProvider(::ModRegistryDataProvider)
		pack.addProvider(::ModItemTagProvider)
		pack.addProvider(::ModBlockTagProvider)
		pack.addProvider(::ModBlockLootTableProvider)
	}

	override fun buildRegistry(registryBuilder: RegistrySetBuilder) {
	}
}