package gay.amethyst.baking.blocks

import gay.amethyst.baking.CozyBaking
import gay.amethyst.baking.items.ModItems.addToTab
import gay.amethyst.baking.util.block.BlockModel
import gay.amethyst.baking.util.block.BlockModelType
import gay.amethyst.baking.util.block.Drop
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.references.BlockItemId
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.TagKey
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour

object ModBlocks {
	val blocks = mutableMapOf<Block, BlockData>()

	// . ݁🍪 ۶ৎ ݁˖🧁. ݁ ~blocks here~ =^. .^= .🍰˚❆ .˚
	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	val KITCHEN_TILE = register("kitchen_tile", Blocks.POLISHED_CALCITE).set { model = BlockModel.CUBE_TILE }
		.addToTab(CreativeModeTabs.BUILDING_BLOCKS).mineWithPickaxe()
	val MILL = register("mill", ::MillBlock, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion()).noModel()
		.addToTab(CreativeModeTabs.FUNCTIONAL_BLOCKS).mineWithAxe()
	val MIXING_BOWL = register("mixing_bowl", ::MixingBowlBlock, Blocks.COPPER_BARS.waxed.unaffected).noModel()
		.addToTab(CreativeModeTabs.FUNCTIONAL_BLOCKS).mineWithPickaxe()
    val STAINLESS_STEEL_BLOCK = register("stainless_steel_block", Blocks.IRON_BLOCK).mineWithPickaxe()

	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	fun init() {

	}

	fun register(
		id: String,
		factory: (BlockBehaviour.Properties) -> Block = ::Block,
		props: BlockBehaviour.Properties = BlockBehaviour.Properties.of(),
		itemProps: Item.Properties?
	): Block {
		val block: Block

		if (itemProps != null) {
			val key = createBlockItemId(id)
			block = Registry.register(BuiltInRegistries.BLOCK, key.block, factory(props.setId(key.block)))

			val item = BlockItem(block, itemProps)
			Registry.register(BuiltInRegistries.ITEM, key.item, item)
		} else {
			val key = createBlockId(id)
			block = Registry.register(BuiltInRegistries.BLOCK, key, factory(props.setId(key)))
		}

		blocks[block] = BlockData(id)
		return block
	}

	fun register(
		id: String,
		factory: (BlockBehaviour.Properties) -> Block = ::Block,
		props: BlockBehaviour.Properties = BlockBehaviour.Properties.of(),
		createItem: Boolean = true
	) = register(
		id, factory, props, if (createItem) Item.Properties().useBlockDescriptionPrefix().setId(
			ResourceKey.create(Registries.ITEM, CozyBaking.id(id))
		) else null
	)

	fun register(id: String, props: BlockBehaviour.Properties, itemProps: Item.Properties?) =
		register(id, ::Block, props, itemProps)

	fun register(id: String, props: BlockBehaviour.Properties, createItem: Boolean = true) =
		register(id, ::Block, props, createItem)

	fun register(
		id: String, factory: (BlockBehaviour.Properties) -> Block, copy: BlockBehaviour, itemProps: Item.Properties?
	) = register(id, factory, BlockBehaviour.Properties.ofFullCopy(copy), itemProps)

	fun register(
		id: String, factory: (BlockBehaviour.Properties) -> Block, copy: BlockBehaviour, createItem: Boolean = true
	) = register(id, factory, BlockBehaviour.Properties.ofFullCopy(copy), createItem)

	fun register(id: String, copy: BlockBehaviour, itemProps: Item.Properties?) = register(id, ::Block, copy, itemProps)

	fun register(id: String, copy: BlockBehaviour, createItem: Boolean = true) = register(id, ::Block, copy, createItem)

	fun createBlockItemId(id: String) = BlockItemId.create(CozyBaking.id(id), CozyBaking.id(id))
	fun createBlockId(id: String) = ResourceKey.create(Registries.BLOCK, CozyBaking.id(id))

	fun Block.addToTab(tab: ResourceKey<CreativeModeTab>, alsoModTab: Boolean = true) = this.also {
		this.asItem().addToTab(tab, alsoModTab)
	}

	val Block.key get() = BuiltInRegistries.BLOCK.getKey(this)

	fun Block.set(data: BlockData.() -> Unit) = this.also { blocks[this]?.data() }

	fun Block.noDatagen() = this.also { blocks[this]?.model = BlockModel.NONE }
	fun Block.noModel() = this.also { blocks[this]?.model = BlockModel.NO_MODEL }
	fun Block.genStateOnly() = this.also { blocks[this]?.model = BlockModel.STATE_ONLY }
	fun Block.genItemOnly() = this.also { blocks[this]?.model = BlockModel.ITEM_ONLY }

	fun Block.tag(vararg tags: TagKey<Block>) = this.also { blocks[this]?.blockTags?.addAll(tags) }
	fun Block.tagItem(vararg tags: TagKey<Item>) = this.also { blocks[this]?.itemTags?.addAll(tags) }

	fun Block.tag(vararg tags: String) =
		this.tag(*tags.map { TagKey.create(Registries.BLOCK, Identifier.parse(it)) }.toTypedArray())

	fun Block.tagItem(vararg tags: String) =
		this.tagItem(*tags.map { TagKey.create(Registries.ITEM, Identifier.parse(it)) }.toTypedArray())

	data class BlockData(val id: String) {
		var name: String? = null
		var modelType: BlockModelType = BlockModelType.TRIVIAL_BLOCK
		var model: BlockModel = BlockModel.CUBE
		var translucent: Boolean = false
		val itemTags: MutableList<TagKey<Item>> = mutableListOf()
		val blockTags: MutableList<TagKey<Block>> = mutableListOf()
		var drops: Drop = Drop.DropSelf
	}

	fun Block.mineWithPickaxe() = tag("minecraft:mineable/pickaxe")
	fun Block.mineWithAxe() = tag("minecraft:mineable/axe")
	fun Block.mineWithShovel() = tag("minecraft:mineable/shovel")
	fun Block.mineWithHoe() = tag("minecraft:mineable/hoe")
	fun Block.needsStoneTool() = tag("minecraft:needs_stone_tool")
	fun Block.needsIronTool() = tag("minecraft:needs_iron_tool")
	fun Block.needsDiamondTool() = tag("minecraft:needs_diamond_tool")
}