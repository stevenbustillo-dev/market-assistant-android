package market_assistant.modules.core.ui

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import market_assistant.modules.core.data.DefaultDispatcher
import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ApplicationCoroutineScope

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ViewModelCoroutineScope

@Module
@InstallIn(SingletonComponent::class)
object ApplicationCoroutineScopeBindings {
    @Provides
    @ApplicationCoroutineScope
    fun provideApplicationCoroutineScope(
        @DefaultDispatcher defaultDispatcher: CoroutineDispatcher
    ): CoroutineScope = CoroutineScope(context = SupervisorJob() + defaultDispatcher)
}

@Module
@InstallIn(ViewModelComponent::class)
object ViewModelCoroutineScopeBindings {
    @Provides
    @ViewModelCoroutineScope
    fun provideViewModelCoroutineScope(): CoroutineScope =
        CoroutineScope(context = SupervisorJob() + Dispatchers.Main.immediate)
}