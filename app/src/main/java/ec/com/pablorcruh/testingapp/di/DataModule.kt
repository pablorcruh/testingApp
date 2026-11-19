package ec.com.pablorcruh.testingapp.di

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ec.com.pablorcruh.testingapp.core.data.coroutines.DefaultDispatchersProvider
import ec.com.pablorcruh.testingapp.core.domain.coroutines.DispatchersProvider
import ec.com.pablorcruh.testingapp.productlist.data.local.database.MiniMarketDatabase
import ec.com.pablorcruh.testingapp.productlist.data.local.database.dao.ProductDao
import ec.com.pablorcruh.testingapp.productlist.data.local.database.dao.PromotionDao
import ec.com.pablorcruh.testingapp.productlist.data.repository.ProductRepositoryImpl
import ec.com.pablorcruh.testingapp.productlist.domain.repository.ProductRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDispatchersProvider(defaultDispatchersProvider: DefaultDispatchersProvider): DispatchersProvider{
        return defaultDispatchersProvider
    }

    @Provides
    @Singleton
    fun providesProductRepository(productRepositoryImpl: ProductRepositoryImpl): ProductRepository{
        return productRepositoryImpl
    }


    @Provides
    fun providesProductDao(database: MiniMarketDatabase): ProductDao{
        return database.productDao()
    }

    @Provides
    fun providesPromotionDao(database: MiniMarketDatabase): PromotionDao{
        return database.promotionDao()
    }

    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context: Context):MiniMarketDatabase{
        return Room.databaseBuilder(
            context = context,
            klass = MiniMarketDatabase::class.java,
            name = "minimarket_database"
        ).build()
    }

}