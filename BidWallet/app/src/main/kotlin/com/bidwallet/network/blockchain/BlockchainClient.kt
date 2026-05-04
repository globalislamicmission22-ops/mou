package com.bidwallet.network.blockchain

interface BlockchainClient {
    suspend fun getBalance(address: String): String
    suspend fun getTransactionCount(address: String): Long
    suspend fun sendTransaction(signedTx: String): String
    suspend fun getGasPrice(): String
    suspend fun getBlockNumber(): Long
    suspend fun getTransaction(hash: String): TransactionData?
    suspend fun getTransactionReceipt(hash: String): TransactionReceipt?
    suspend fun estimateGas(to: String, data: String, value: String): String
}

data class TransactionData(
    val hash: String,
    val from: String,
    val to: String,
    val value: String,
    val gas: String,
    val gasPrice: String,
    val input: String,
    val nonce: Long,
    val blockNumber: Long?,
    val status: String?
)

data class TransactionReceipt(
    val transactionHash: String,
    val blockNumber: Long,
    val blockHash: String,
    val from: String,
    val to: String,
    val gasUsed: String,
    val cumulativeGasUsed: String,
    val contractAddress: String?,
    val logs: List<String>,
    val status: Boolean
)