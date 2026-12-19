package market_assistant.modules.calculator.data

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import market_assistant.modules.calculator.domain.Measurement
import market_assistant.modules.calculator.domain.MeasurementRepository
import market_assistant.modules.calculator.domain.Product
import market_assistant.modules.calculator.domain.ProductRepository
import market_assistant.modules.core.data.DefaultDispatcher
import javax.inject.Inject

class DefaultProductRepository @Inject constructor(
    private val measurementRepository: MeasurementRepository,
    @DefaultDispatcher private val coroutineDispatcher: CoroutineDispatcher,
) : ProductRepository {
    private val products = mutableListOf<Product>()
    private var productsBaseMeasurement: Measurement? = null
    private var bestProduct: Product? = null

    override suspend fun getAllProducts(): List<Product> = withContext(coroutineDispatcher) {
        products.toList()
    }

    override suspend fun getProductsBaseMeasurement(): Measurement? =
        withContext(coroutineDispatcher) {
            productsBaseMeasurement
        }

    override suspend fun getBestProduct(): Product? = withContext(coroutineDispatcher) {
        bestProduct
    }

    override suspend fun addProduct(product: Product): Result<Unit> =
        withContext(coroutineDispatcher) {
            if (products.isNotEmpty() && productsBaseMeasurement?.category?.code != product.measurement.category.code) {
                return@withContext Result.failure(Throwable("product measurement category mismatch"))
            }
            if (products.isEmpty()) {
                productsBaseMeasurement =
                    measurementRepository.getBaseMeasurement(product.measurement.category)
            }
            products.add(product)
            if (products.size > 1) {
                bestProduct = products.maxByOrNull { it.getAmountByPrice() }
            }
            return@withContext Result.success(Unit)
        }

    override suspend fun removeProduct(index: Int): Result<Unit> =
        withContext(coroutineDispatcher) {
            try {
                products.removeAt(index)
            } catch (_: Exception) {
                return@withContext Result.failure(Throwable("index '$index' not allowed"))
            }
            if (products.size < 2) {
                bestProduct = null
            }
            if (products.isEmpty()) {
                productsBaseMeasurement = null
            }
            return@withContext Result.success(Unit)
        }

    override suspend fun removeAll() = withContext(coroutineDispatcher) {
        products.clear()
        bestProduct = null
        productsBaseMeasurement = null
    }
}