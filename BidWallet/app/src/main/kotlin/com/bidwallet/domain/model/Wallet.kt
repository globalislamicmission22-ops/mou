package com.bidwallet.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wallets")
data class Wallet(
    @PrimaryKey
    val id: String,
    val address: String,
    val name: String,
    val blockchain: String,
    val publicKey: String,
    val encryptedPrivateKey: String,
    val balance: String = "0",
    val usdValue: String = "0.00",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false,
    val isArchived: Boolean = false,
    val derivationPath: String = "m/44'/60'/0'/0"
)