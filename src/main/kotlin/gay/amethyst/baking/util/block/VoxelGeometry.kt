package gay.amethyst.baking.util.block

import net.minecraft.core.Direction
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape

fun VoxelShape.rotateY(dir: Direction): VoxelShape {
	if (dir == Direction.NORTH) return this
	var out = Shapes.empty()
	forAllBoxes { x1, y1, z1, x2, y2, z2 ->
		val [rx1, rz1, rx2, rz2] = when (dir) {
			Direction.SOUTH -> listOf(1.0 - x2, 1.0 - z2, 1.0 - x1, 1.0 - z1)
			Direction.WEST -> listOf(z1, 1.0 - x2, z2, 1.0 - x1)
			Direction.EAST -> listOf(1.0 - z2, x1, 1.0 - z1, x2)
			else -> listOf(x1, z1, x2, z2)
		}
		out = Shapes.or(out, Shapes.box(rx1, y1, rz1, rx2, y2, rz2))
	}
	return out
}