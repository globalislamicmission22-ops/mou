# BidWallet - Multi-Chain Crypto Wallet

A non-custodial, secure, multi-blockchain cryptocurrency wallet for Android.

## Features

- 🔐 **Non-Custodial**: Your keys, your coins
- ⛓️ **Multi-Chain**: Ethereum, Polygon, BSC, Solana, and more
- 🔒 **Security First**: Android Keystore, biometric authentication
- 💳 **Easy Management**: Create, import, and manage wallets
- 📊 **Transaction History**: Track all transactions
- ⚡ **Fast & Reliable**: Direct blockchain connections

## Quick Start

1. Clone the repository
2. Open in Android Studio
3. Run `Build → Make Project`
4. Click Run

## Architecture

- Clean Architecture (Presentation, Domain, Data layers)
- MVVM + MVI pattern
- Jetpack Compose for UI
- Coroutines for async operations
- Hilt for dependency injection

## Supported Blockchains

- Ethereum
- Polygon
- Binance Smart Chain
- Arbitrum
- Optimism
- Solana
- Avalanche
- Fantom

## Security

⚠️ **IMPORTANT**: This is beta software. Test on testnet first.

- Private keys encrypted with AES-256-GCM
- Hardware-backed Android Keystore
- Biometric authentication
- No keys leave the device

## License

MIT License