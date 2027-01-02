package gay.amethyst.baking.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import java.util.concurrent.CompletableFuture

class ModRegistryDataProvider(output: FabricPackOutput, registryLookup: CompletableFuture<HolderLookup.Provider>) :
	FabricDynamicRegistryProvider(output, registryLookup) {
	override fun configure(
		registries: HolderLookup.Provider, entries: Entries
	) {
	}

	override fun getName(): String = "Cozy Baking Data Provider"
}