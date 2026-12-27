package gay.amethyst.baking.client.data

import gay.amethyst.baking.blocks.ModBlocks
import gay.amethyst.baking.client.util.AmeStringFormatting.snakeToTitle
import gay.amethyst.baking.items.ModItems
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class ModEnglishLangProvider(packOutput: FabricPackOutput, registryLookup: CompletableFuture<HolderLookup.Provider>) :
	FabricLanguageProvider(packOutput, "en_us", registryLookup) {
	override fun generateTranslations(
		registryLookup: HolderLookup.Provider, translationBuilder: TranslationBuilder
	) {
		ModItems.items.forEach { [item, data] ->
			translationBuilder.add(item, data.name ?: data.id.snakeToTitle())
		}

		ModBlocks.blocks.forEach { [block, data] ->
			translationBuilder.add(block, data.name ?: data.id.snakeToTitle())
		}

		packOutput.modContainer.findPath("assets/baking/lang/en_us.template.json").ifPresent {
			translationBuilder.add(it)
		}
	}
}