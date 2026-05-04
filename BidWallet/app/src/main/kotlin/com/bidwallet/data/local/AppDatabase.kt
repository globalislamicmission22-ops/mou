package com.bidwallet.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.bidwallet.domain.model.Wallet
import com.bidwallet.domain.model.Transaction

@Database(
    entities = [Wallet::class, Transaction::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun walletDao(): WalletDao
    abstract fun transactionDao(): TransactionDao
}