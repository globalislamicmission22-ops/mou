package com.bidwallet.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey
    val id: String,
    val hash: String,
    val from: String,
    val to: String,
    val value: String,
    val gasPrice: String,
    val gasUsed: String?,
    val gasLimit: String,
    val nonce: Long,
    val status: String,
    val timestamp: Long,
    val blockchain: String,
    val type: String,
    val walletId: String,
    val fee: String = "0"
)