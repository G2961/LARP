package ru.larp.warp

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch
import ru.larp.warp.ui.main.LarpViewModel
import ru.larp.warp.ui.main.MainScreen
import ru.larp.warp.ui.main.SettingsScreen
import ru.larp.warp.ui.theme.Accent
import ru.larp.warp.ui.theme.Card
import ru.larp.warp.ui.theme.LarpTheme
import ru.larp.warp.ui.theme.TextDim
import ru.larp.warp.ui.theme.TextPrimary

class MainActivity : ComponentActivity() {

    private val viewModel: LarpViewModel by viewModels()

    // Лаунчер системного диалога разрешения VPN (VpnService.prepare)
    private val vpnPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) { result ->
        viewModel.onVpnPermissionResult(result.resultCode == Activity.RESULT_OK)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Подписка на запросы разрешения от ViewModel
        lifecycleScopeLaunch()

        setContent { LarpRoot(viewModel) }
    }

    private fun lifecycleScopeLaunch() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.vpnPermissionRequest.collect { intent ->
                    vpnPermissionLauncher.launch(intent)
                }
            }
        }
    }
}

@Composable
private fun LarpRoot(viewModel: LarpViewModel) {
    val navController = rememberNavController()
    val errorMessage by viewModel.errorMessage.collectAsState()

    LarpTheme {
        NavHost(navController = navController, startDestination = "main") {
            composable("main") {
                MainScreen(
                    viewModel = viewModel,
                    onOpenSettings = { navController.navigate("settings") },
                )
            }
            composable("settings") {
                SettingsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                )
            }
        }

        if (errorMessage != null) {
            AlertDialog(
                onDismissRequest = viewModel::clearError,
                containerColor = Card,
                title = {
                    Text(
                        text = "Подключение к VPN",
                        color = TextPrimary,
                    )
                },
                text = {
                    Text(
                        text = errorMessage.orEmpty(),
                        color = TextDim,
                    )
                },
                confirmButton = {
                    TextButton(onClick = viewModel::clearError) {
                        Text(text = "Понятно", color = Accent)
                    }
                },
            )
        }
    }
}
