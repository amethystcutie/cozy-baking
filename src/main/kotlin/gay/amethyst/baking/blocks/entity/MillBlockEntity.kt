package gay.amethyst.baking.blocks.entity

import com.geckolib.animatable.GeoBlockEntity
import com.geckolib.animatable.instance.AnimatableInstanceCache
import com.geckolib.animatable.manager.AnimatableManager
import com.geckolib.animation.AnimationController
import com.geckolib.animation.RawAnimation
import com.geckolib.util.GeckoLibUtil
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState

class MillBlockEntity(pos: BlockPos, state: BlockState) : BlockEntity(ModBlockEntities.MILL, pos, state), GeoBlockEntity {
	private val geoCache = GeckoLibUtil.createInstanceCache(this);

	override fun registerControllers(controllers: AnimatableManager.ControllerRegistrar) {
		controllers.add(
			AnimationController<MillBlockEntity>("spin", 0) { state ->
				state.setAndContinue(RawAnimation.begin().thenLoop("spin"))
			}
		)
	}

	override fun getAnimatableInstanceCache(): AnimatableInstanceCache = this.geoCache
}