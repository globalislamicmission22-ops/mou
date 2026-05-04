package com.bidwallet.data.local

import androidx.room.*
import com.bidwallet.domain.model.Wallet
import kotlinx.coroutines.flow.Flow

@Dao
interface WalletDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(wallet: Wallet)

    @Update
    suspend fun update(wallet: Wallet)

    @Delete
    suspend fun delete(wallet: Wallet)

    @Query("DELETE FROM wallets WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("SELECT * FROM wallets WHERE id = :id")
    suspend fun getWallet(id: String): Wallet?

    @Query("SELECT * FROM wallets WHERE id = :id")
    fun observeWallet(id: String): Flow<Wallet?>

    @Query("SELECT * FROM wallets WHERE isArchived = 0 ORDER BY createdAt DESC")
    suspend fun getAllWallets(): List<Wallet>

    @Query("SELECT * FROM wallets WHERE isArchived = 0 ORDER BY createdAt DESC")
    fun observeAllWallets(): Flow<List<Wallet>>

    @Query("SELECT * FROM wallets WHERE isFavorite = 1")
    fun observeFavoriteWallets(): Flow<List<Wallet>>

    @Query("UPDATE wallets SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavorite(id: String, isFavorite: Boolean)
}