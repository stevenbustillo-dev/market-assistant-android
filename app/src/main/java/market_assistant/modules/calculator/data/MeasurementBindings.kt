package market_assistant.modules.calculator.data

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import market_assistant.modules.calculator.domain.MeasurementRepository

@Module
@InstallIn(ViewModelComponent::class)
abstract class MeasurementBindings {
    @Binds
    @ViewModelScoped
    abstract fun bindMeasurementRepository(implementation: DefaultMeasurementRepository): MeasurementRepository
}