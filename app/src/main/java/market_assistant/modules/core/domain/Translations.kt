package market_assistant.modules.core.domain

data class Translations(
    private val languages: Map<Language, Translation> = emptyMap()
) {
    init {
        require(Language.default in languages) {
            "languages must include the default language '(${Language.default.iso2})' entry"
        }
    }

    fun getTranslation(language: Language = Language.default): Translation =
        languages[language] ?: languages[Language.default].takeIf { language != Language.default }
        ?: languages.values.firstOrNull() ?: Translation.default
}