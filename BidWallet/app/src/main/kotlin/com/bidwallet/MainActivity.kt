package com.bidwallet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bidwallet.presentation.ui.screens.home.HomeScreen
import com.bidwallet.presentation.ui.screens.onboarding.OnboardingScreen
import com.bidwallet.presentation.ui.screens.wallet.WalletDetailScreen
import com.bidwallet.presentation.ui.screens.send.SendScreen
import com.bidwallet.presentation.ui.screens.receive.ReceiveScreen
import com.bidwallet.presentation.ui.screens.settings.SettingsScreen
import com.bidwallet.presentation.ui.theme.BidWalletTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BidWalletTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BidWalletNavigation()
                }
            }
        }
    }
}

@Composable
fun BidWalletNavigation() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = "onboarding"
    ) {
        composable("onboarding") {
            OnboardingScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
            )
        }
        
        composable("home") {
            HomeScreen(
                onWalletClick = { walletId ->
                    navController.navigate("wallet/$walletId")
                },
                onSendClick = { walletId ->
                    navController.navigate("send/$walletId")
                },
                onReceiveClick = { walletId ->
                    navController.navigate("receive/$walletId")
                },
                onSettingsClick = {
                    navController.navigate("settings")
                }
            )
        }
        
        composable("wallet/{walletId}") { backStackEntry ->
            val walletId = backStackEntry.arguments?.getString("walletId") ?: return@composable
            WalletDetailScreen(
                walletId = walletId,
                onBackClick = { navController.popBackStack() },
                onSendClick = { navController.navigate("send/$walletId") },
                onReceiveClick = { navController.navigate("receive/$walletId") }
            )
        }
        
        composable("send/{walletId}") { backStackEntry ->
            val walletId = backStackEntry.arguments?.getString("walletId") ?: return@composable
            SendScreen(
                walletId = walletId,
                onBackClick = { navController.popBackStack() },
                onSuccess = { navController.popBackStack() }
            )
        }
        
        composable("receive/{walletId}") { backStackEntry ->
            val walletId = backStackEntry.arguments?.getString("walletId") ?: return@composable
            ReceiveScreen(
                walletId = walletId,
                onBackClick = { navController.popBackStack() }
            )
        }
        
        composable("settings") {
            SettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}