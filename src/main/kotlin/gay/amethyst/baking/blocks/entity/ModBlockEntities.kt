package gay.amethyst.baking.blocks.entity

import gay.amethyst.baking.CozyBaking
import gay.amethyst.baking.blocks.ModBlocks
import net.fabricmc.fabric.api.`object`.builder.v1.block.entity.FabricBlockEntityTypeBuilder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityType

object ModBlockEntities {
	// . ݁🍪 ۶ৎ ݁˖🧁. ݁ ~block entities here~ =^. .^= .🍰˚❆ .˚
	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	val MILL = register("mill", ::MillBlockEntity, ModBlocks.MILL)
    val MIXING_BOWL = register("mixing_bowl", ::MixingBowlBlockEntity, ModBlocks.MIXING_BOWL)

	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	private fun <T : BlockEntity> register(
		name: String, factory: FabricBlockEntityTypeBuilder.Factory<out T>, vararg blocks: Block
	): BlockEntityType<T> {
		val id = CozyBaking.id(name)
		return Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE,
			id,
			FabricBlockEntityTypeBuilder.create(factory, *blocks).build()
		)
	}
}