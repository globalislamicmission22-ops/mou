package com.bidwallet.presentation.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.bidwallet.presentation.viewmodel.WalletListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: WalletListViewModel = hiltViewModel(),
    onWalletClick: (String) -> Unit,
    onSendClick: (String) -> Unit,
    onReceiveClick: (String) -> Unit,
    onSettingsClick: () -> Unit
) {
    val wallets by viewModel.wallets.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BidWallet") },
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(Icons.Default.Settings, "Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Navigate to create wallet */ }
            ) {
                Icon(Icons.Default.Add, "Add Wallet")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    "Your Wallets",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(wallets) { wallet ->
                WalletCard(
                    wallet = wallet,
                    onWalletClick = { onWalletClick(wallet.id) },
                    onSendClick = { onSendClick(wallet.id) },
                    onReceiveClick = { onReceiveClick(wallet.id) }
                )
            }
        }
    }
}

@Composable
fun WalletCard(
    wallet: com.bidwallet.domain.model.Wallet,
    onWalletClick: () -> Unit,
    onSendClick: () -> Unit,
    onReceiveClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        onClick = onWalletClick
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(wallet.name, fontWeight = FontWeight.Bold)
                    Text(wallet.blockchain, fontSize = 12.sp)
                }
                Text(wallet.balance, fontWeight = FontWeight.Bold)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onSendClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(32.dp)
                ) {
                    Text("Send")
                }
                OutlinedButton(
                    onClick = onReceiveClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(32.dp)
                ) {
                    Text("Receive")
                }
            }
        }
    }
}