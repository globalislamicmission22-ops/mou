package com.bidwallet.network.blockchain

import javax.inject.Singleton

@Singleton
class MultiChainManager {
    private val chains = mutableMapOf<String, BlockchainClient>()

    fun registerChain(chainId: String, client: BlockchainClient) {
        chains[chainId] = client
    }

    fun getChain(chainId: String): BlockchainClient? = chains[chainId]

    fun getAvailableChains(): List<String> = chains.keys.toList()

    fun isChainSupported(chainId: String): Boolean = chains.containsKey(chainId)

    enum class Chain(
        val id: String,
        val name: String,
        val rpcUrl: String,
        val chainId: Long,
        val currency: String
    ) {
        ETHEREUM("ethereum", "Ethereum", "https://eth-mainnet.alchemyapi.io/v2/", 1, "ETH"),
        POLYGON("polygon", "Polygon", "https://polygon-mainnet.g.alchemy.com/v2/", 137, "MATIC"),
        BSC("bsc", "Binance Smart Chain", "https://bsc-dataseed.binance.org", 56, "BNB"),
        ARBITRUM("arbitrum", "Arbitrum", "https://arb1.arbitrum.io/rpc", 42161, "ETH"),
        OPTIMISM("optimism", "Optimism", "https://mainnet.optimism.io", 10, "ETH"),
        SOLANA("solana", "Solana", "https://api.mainnet-beta.solana.com", 101, "SOL"),
        AVALANCHE("avalanche", "Avalanche", "https://api.avax.network/ext/bc/C/rpc", 43114, "AVAX"),
        FANTOM("fantom", "Fantom", "https://rpc.fantom.network", 250, "FTM")
    }
}