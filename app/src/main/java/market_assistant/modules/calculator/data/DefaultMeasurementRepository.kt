package market_assistant.modules.calculator.data

import market_assistant.modules.calculator.domain.Measurement
import market_assistant.modules.calculator.domain.MeasurementCategory
import market_assistant.modules.calculator.domain.MeasurementRepository
import market_assistant.modules.core.domain.Language
import market_assistant.modules.core.domain.Translation
import market_assistant.modules.core.domain.Translations
import javax.inject.Inject

class DefaultMeasurementRepository @Inject constructor() : MeasurementRepository {
    override suspend fun getAllMeasurementCategories(): List<MeasurementCategory> {
        return emptyList()
    }

    override suspend fun getAllMeasurements(category: MeasurementCategory): List<Measurement> {
        return emptyList()
    }

    override suspend fun getBaseMeasurement(category: MeasurementCategory): Measurement {
        return Measurement(
            code = "",
            translations = Translations(languages = mapOf(Language.default to Translation())),
            category = MeasurementCategory(
                code = "",
                translations = Translations(languages = mapOf(Language.default to Translation())),
            ),
            factor = 1.0,
            isBaseMeasurement = true,
        )
    }
}