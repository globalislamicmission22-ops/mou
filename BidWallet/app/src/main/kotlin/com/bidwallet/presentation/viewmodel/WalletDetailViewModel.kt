package com.bidwallet.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.bidwallet.data.repository.WalletRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class WalletDetailViewModel @Inject constructor(
    private val walletRepository: WalletRepositoryImpl,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val walletId: String = savedStateHandle.get<String>("walletId") ?: ""
    val wallet = walletRepository.observeWallets()
    val transactions = walletRepository.getTransactions(walletId)
}