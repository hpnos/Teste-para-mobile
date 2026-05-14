package om.example.myapplication.navigation

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import om.example.myapplication.cancel.CancellationSuccessScreen
import om.example.myapplication.cancel.CancelPolicyScreen
import om.example.myapplication.cancel.CancelReasonScreen
import om.example.myapplication.cancel.CancelRoutes
import om.example.myapplication.cancel.RefundSummaryScreen
import om.example.myapplication.cancel.TicketCancelUiState

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    var cancelState by remember {
        mutableStateOf(TicketCancelUiState())
    }

    NavHost(
        navController = navController,
        startDestination = CancelRoutes.POLICY
    ) {
        composable(CancelRoutes.POLICY) {
            CancelPolicyScreen(
                state = cancelState,
                onBackClick = {
                    // Por enquanto, manter vazio
                },
                onContinueClick = {
                    navController.navigate(CancelRoutes.REASON)
                },
                onKeepTicketClick = {
                    Toast.makeText(context, "Ingresso mantido", Toast.LENGTH_SHORT).show()
                }
            )
        }

        composable(CancelRoutes.REASON) {
            CancelReasonScreen(
                state = cancelState,
                onStateChange = { cancelState = it },
                onBackClick = {
                    navController.popBackStack()
                },
                onContinueClick = {
                    navController.navigate(CancelRoutes.SUMMARY)
                }
            )
        }

        composable(CancelRoutes.SUMMARY) {
            RefundSummaryScreen(
                state = cancelState,
                onBackClick = {
                    navController.popBackStack()
                },
                onConfirmCancelClick = {
                    navController.navigate(CancelRoutes.SUCCESS) {
                        popUpTo(CancelRoutes.POLICY) { inclusive = true }
                    }
                }
            )
        }

        composable(CancelRoutes.SUCCESS) {
            CancellationSuccessScreen(
                state = cancelState,
                onRefundStatusClick = {
                    Toast.makeText(
                        context,
                        "Abrindo status do reembolso...",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                onBackToHomeClick = {
                    navController.navigate(CancelRoutes.POLICY) {
                        popUpTo(CancelRoutes.SUCCESS) { inclusive = true }
                    }
                }
            )
        }
    }
}
