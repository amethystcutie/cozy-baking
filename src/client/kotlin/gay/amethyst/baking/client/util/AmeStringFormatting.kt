package gay.amethyst.baking.client.util

object AmeStringFormatting {
	fun String.snakeToTitle() = this.split('_').joinToString(" ") { word ->
		word.replaceFirstChar { c -> c.uppercase() }
	}
}