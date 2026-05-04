package com.bidwallet.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.bidwallet.data.repository.WalletRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class WalletListViewModel @Inject constructor(
    private val walletRepository: WalletRepositoryImpl
) : ViewModel() {
    val wallets = walletRepository.observeWallets()
}