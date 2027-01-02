package gay.amethyst.baking.blocks.entity

import gay.amethyst.baking.CozyBaking
import gay.amethyst.baking.recipe.ModRecipes
import gay.amethyst.baking.recipe.custom.BakingRecipeInput
import gay.amethyst.baking.util.entity.InventoryHelper
import net.minecraft.core.BlockPos
import net.minecraft.core.NonNullList
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.Container
import net.minecraft.world.ContainerHelper
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.storage.ValueInput
import net.minecraft.world.level.storage.ValueOutput

class MixingBowlBlockEntity(pos: BlockPos, state: BlockState) : BlockEntity(ModBlockEntities.MIXING_BOWL, pos, state),
	InventoryHelper {

	override fun isAllowedItem(stack: ItemStack) = !stack.isDamageableItem

	override val items: NonNullList<ItemStack> = create(9)

	override fun stillValid(player: Player): Boolean = Container.stillValidBlockEntity(this, player)

	override fun saveAdditional(output: ValueOutput) {
		super.saveAdditional(output)
		ContainerHelper.saveAllItems(output, items)
	}

	override fun loadAdditional(input: ValueInput) {
		super.loadAdditional(input)
		ContainerHelper.loadAllItems(input, items)
	}

	fun craft(level: ServerLevel): Boolean {
		CozyBaking.LOGGER.warn("attempting craft")

		val input = BakingRecipeInput(items)
		val maybeRecipe = level.recipeAccess().getRecipeFor(ModRecipes.BAKING.type, input, level)
		if (maybeRecipe.isEmpty) {
			CozyBaking.LOGGER.warn("did not find recipe")
			return false
		}
		val recipe = maybeRecipe.get().value
		val result = recipe.assemble(input).copy()

		recipe.ingredients.forEach { ingredient ->
			items.forEach { stack ->
				if (ingredient.test(stack)) {
					CozyBaking.LOGGER.warn("consumed $stack")
					stack.shrink(ingredient.count)
				}
			}
		}

		addItem(result)
		setChanged()
		CozyBaking.LOGGER.warn("crafted $result")

		return true
	}
}