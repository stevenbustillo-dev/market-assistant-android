package market_assistant.modules.calculator.data

import market_assistant.modules.calculator.domain.Measurement
import market_assistant.modules.calculator.domain.MeasurementRepository
import market_assistant.modules.calculator.domain.Product
import market_assistant.modules.calculator.domain.ProductRepository

class DefaultProductRepository(private val measurementRepository: MeasurementRepository) :
    ProductRepository {
    private val products = mutableListOf<Product>()
    private var productsBaseMeasurement: Measurement? = null
    private var bestProduct: Product? = null

    override suspend fun getAllProducts(): List<Product> = products.toList()

    override suspend fun getProductsBaseMeasurement(): Measurement? = productsBaseMeasurement

    override suspend fun getBestProduct(): Product? = bestProduct

    override suspend fun addProduct(product: Product): Result<Unit> {
        if (products.isNotEmpty() && productsBaseMeasurement?.category?.code != product.measurement.category.code) {
            return Result.failure(Throwable("product measurement category mismatch"))
        }
        if (products.isEmpty()) {
            productsBaseMeasurement =
                measurementRepository.getBaseMeasurement(product.measurement.category)
        }
        products.add(product)
        if (products.size > 1) {
            bestProduct = products.maxByOrNull { it.getAmountByPrice() }
        }
        return Result.success(Unit)
    }

    override suspend fun removeProduct(index: Int): Result<Unit> {
        try {
            products.removeAt(index)
        } catch (_: Exception) {
            return Result.failure(Throwable("index '$index' not allowed"))
        }
        if (products.size < 2) {
            bestProduct = null
        }
        if (products.isEmpty()) {
            productsBaseMeasurement = null
        }
        return Result.success(Unit)
    }

    override suspend fun removeAll() {
        products.clear()
        bestProduct = null
        productsBaseMeasurement = null
    }
}