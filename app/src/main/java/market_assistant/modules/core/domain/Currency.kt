package market_assistant.modules.core.domain

enum class Currency(
    val iso3: String,
    val symbol: String,
    val translations: Translations,
) {
    USD(
        iso3 = "usd",
        symbol = "$",
        translations = Translations(
            mapOf(
                Language.SPANISH to Translation(
                    singular = "Dólar estadounidense", plural = "Dólares estadounidenses"
                ),
                Language.ENGLISH to Translation(
                    singular = "US Dollar", plural = "US Dollars"
                ),
            )
        ),
    ),
    NIO(
        iso3 = "nio",
        symbol = "C$",
        translations = Translations(
            mapOf(
                Language.SPANISH to Translation(
                    singular = "Córdoba nicaragüense", plural = "Córdobas nicaragüenses"
                ),
                Language.ENGLISH to Translation(
                    singular = "Nicaraguan Cordoba", plural = "Nicaraguan Cordobas"
                ),
            )
        ),
    );

    init {
        require(iso3.length == 3) {
            "iso3 must be exactly 3 digits long"
        }
    }

    companion object {
        val default = USD
    }
}