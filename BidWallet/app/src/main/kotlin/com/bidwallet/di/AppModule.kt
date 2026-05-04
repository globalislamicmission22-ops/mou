package com.bidwallet.di

import android.content.Context
import androidx.room.Room
import com.bidwallet.data.local.AppDatabase
import com.bidwallet.network.blockchain.MultiChainManager
import com.bidwallet.security.BiometricAuth
import com.bidwallet.security.EncryptionManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "bidwallet_db"
        ).build()
    }

    @Singleton
    @Provides
    fun provideEncryptionManager(
        @ApplicationContext context: Context
    ): EncryptionManager {
        return EncryptionManager(context)
    }

    @Singleton
    @Provides
    fun provideBiometricAuth(
        @ApplicationContext context: Context
    ): BiometricAuth {
        return BiometricAuth(context)
    }

    @Singleton
    @Provides
    fun provideMultiChainManager(): MultiChainManager {
        return MultiChainManager()
    }
}