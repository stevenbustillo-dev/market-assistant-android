package market_assistant.modules.core.domain

enum class Language(val iso2: String, val endonym: String) {
    SPANISH(iso2 = "es", endonym = "Español"), ENGLISH(iso2 = "en", endonym = "English");

    init {
        require(iso2.length == 2) {
            "iso2 must be exactly 2 digits long"
        }
    }

    companion object {
        val default = SPANISH
    }
}