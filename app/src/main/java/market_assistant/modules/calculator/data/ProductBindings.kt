package market_assistant.modules.calculator.data

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import market_assistant.modules.calculator.domain.ProductRepository

@Module
@InstallIn(ViewModelComponent::class)
abstract class ProductBindings {
    @Binds
    @ViewModelScoped
    abstract fun bindProductRepository(implementation: DefaultProductRepository): ProductRepository
}