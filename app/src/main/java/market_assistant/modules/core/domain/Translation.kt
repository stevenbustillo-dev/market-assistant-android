package market_assistant.modules.core.domain

data class Translation(
    val singular: String = "",
    val plural: String = "",
) {
    companion object {
        val default = Translation()
    }
}