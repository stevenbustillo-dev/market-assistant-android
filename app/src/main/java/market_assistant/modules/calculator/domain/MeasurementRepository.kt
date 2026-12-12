package market_assistant.modules.calculator.domain

interface MeasurementRepository {
    suspend fun getAllMeasurementCategories(): List<MeasurementCategory>
    suspend fun getAllMeasurements(category: MeasurementCategory): List<Measurement>
    suspend fun getBaseMeasurement(category: MeasurementCategory): Measurement
}