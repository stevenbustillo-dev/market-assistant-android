package market_assistant.modules.calculator.domain

interface ProductRepository {
    suspend fun getAllProducts(): List<Product>
    suspend fun getProductsBaseMeasurement(): Measurement?
    suspend fun getBestProduct(): Product?
    suspend fun addProduct(product: Product): Result<Unit>
    suspend fun removeProduct(index: Int): Result<Unit>
    suspend fun removeAll()
}