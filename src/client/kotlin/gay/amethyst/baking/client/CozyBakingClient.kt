package gay.amethyst.baking.client

import com.geckolib.renderer.GeoBlockRenderer
import gay.amethyst.baking.blocks.entity.ModBlockEntities
import net.fabricmc.api.ClientModInitializer
import net.minecraft.client.core.registries.BuiltInClientRegistries
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers
import net.minecraft.core.WritableRegistry

object CozyBakingClient : ClientModInitializer {
	override fun onInitializeClient() {
		BlockEntityRenderers.register(
			BuiltInClientRegistries.BLOCK_ENTITY_RENDERER as WritableRegistry<BlockEntityRendererProvider<*, *>>,
			ModBlockEntities.MILL
		) { context -> GeoBlockRenderer(context, ModBlockEntities.MILL) }
	}
}