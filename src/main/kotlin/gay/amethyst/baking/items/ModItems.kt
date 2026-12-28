package gay.amethyst.baking.items

import gay.amethyst.baking.CozyBaking
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.TextColor
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.TagKey
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.ItemStackTemplate
import net.minecraft.world.item.Items

object ModItems {
	val COZY_BAKING_TAB_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), CozyBaking.id("creative_tab"))
	val COZY_BAKING_TAB = FabricCreativeModeTab.builder()
		.icon { ItemStack(Items.COOKIE) }
		.title(Component.translatable("creativeTab.baking").withColor(TextColor.YELLOW))
		.build()

	val items = mutableMapOf<Item, ItemData>()
	private val tabRegistry = mutableMapOf<ResourceKey<CreativeModeTab>, MutableList<Item>>()

	// . ݁🍪 ۶ৎ ݁˖🧁. ݁ ~items here~ =^. .^= .🍰˚❆ .˚
	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	val FLOUR = register("flour").addToTab(CreativeModeTabs.INGREDIENTS)
	val BUTTER = register("butter").addToTab(CreativeModeTabs.INGREDIENTS)
	val MORTAR = register("mortar", ::CraftingToolItem, Item.Properties().stacksTo(1).durability(128)).addToTab(CreativeModeTabs.TOOLS_AND_UTILITIES)
	val SPOON = register("spoon", ::CraftingToolItem, Item.Properties().stacksTo(1).durability(128)).addToTab(CreativeModeTabs.TOOLS_AND_UTILITIES).set { model = ItemModel.HANDHELD }
	val SPATULA = register("spatula", ::CraftingToolItem, Item.Properties().stacksTo(1).durability(128)).addToTab(CreativeModeTabs.TOOLS_AND_UTILITIES).set { model = ItemModel.HANDHELD }
	val WHISK = register("whisk", ::CraftingToolItem, Item.Properties().stacksTo(1).durability(128)).addToTab(CreativeModeTabs.TOOLS_AND_UTILITIES).set { model = ItemModel.HANDHELD }

	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	fun register(
		id: String, factory: (Item.Properties) -> Item = ::Item, props: Item.Properties = Item.Properties()
	): Item {
		val key = createId(id)
		val item = factory(props.setId(key))
		Registry.register(BuiltInRegistries.ITEM, key, item)
		items[item] = ItemData(id)
		return item
	}

	fun register(id: String, props: Item.Properties = Item.Properties()) = register(id, ::Item, props)

	val Item.id get() = BuiltInRegistries.ITEM.getKey(this)
	val Item.key get() = ResourceKey.create(Registries.ITEM, id)

	fun createId(id: String) = ResourceKey.create(Registries.ITEM, CozyBaking.id(id))

	fun Item.addToTab(tab: ResourceKey<CreativeModeTab>? = null, alsoModTab: Boolean = true) = this.also {
		if (tab != null) {
			tabRegistry.getOrPut(tab) { mutableListOf() }.add(this)
		}
		if (alsoModTab) {
			tabRegistry.getOrPut(COZY_BAKING_TAB_KEY) { mutableListOf() }.add(this)
		}
	}

	fun init() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, COZY_BAKING_TAB_KEY, COZY_BAKING_TAB)

		tabRegistry.forEach { [key, items] ->
			CreativeModeTabEvents.modifyOutputEvent(key).register { tab -> items.forEach { item -> tab.accept(item) } }
		}
	}

	fun Item.set(data: ItemData.() -> Unit) = this.also { items[this]?.data() }

	fun Item.tag(vararg tags: TagKey<Item>) = this.also { items[this]?.tags?.addAll(tags) }
	fun Item.tag(vararg tags: String) =
		this.tag(*tags.map { TagKey.create(Registries.ITEM, Identifier.parse(it)) }.toTypedArray())

	data class ItemData(val id: String) {
		var name: String? = null
		var model: ItemModel = ItemModel.ITEM
		val tags = mutableListOf<TagKey<Item>>()
	}

	enum class ItemModel {
		ITEM, HANDHELD, NONE
	}
}