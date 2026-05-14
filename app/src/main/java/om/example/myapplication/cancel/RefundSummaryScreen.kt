package om.example.myapplication.cancel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import om.example.myapplication.cancel.components.CancelConfirmationSheet
import om.example.myapplication.cancel.components.CancelInfoRow
import om.example.myapplication.cancel.components.CancelProgressBar
import om.example.myapplication.cancel.components.CancelTopBar
import om.example.myapplication.cancel.components.MiniTicketCard
import om.example.myapplication.cancel.components.PrimaryGradientButton
import om.example.myapplication.cancel.components.SecondaryOutlineButton
import om.example.myapplication.ui.theme.OrangePrimary
import om.example.myapplication.ui.theme.ScreenBackground
import om.example.myapplication.ui.theme.TextPrimary
import om.example.myapplication.ui.theme.TextSecondary

@Composable
fun RefundSummaryScreen(
    state: TicketCancelUiState,
    onBackClick: () -> Unit,
    onConfirmCancelClick: () -> Unit
) {
    var showConfirmSheet by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = ScreenBackground,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ScreenBackground)
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PrimaryGradientButton(
                    text = "CONFIRMAR CANCELAMENTO",
                    onClick = { showConfirmSheet = true }
                )
                SecondaryOutlineButton(text = "VOLTAR", onClick = onBackClick)
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            CancelTopBar(title = "Resumo do Reembolso", onBackClick = onBackClick)
            CancelProgressBar(currentStep = 3, completed = true)

            Spacer(modifier = Modifier.height(16.dp))
            MiniTicketCard(
                eventName = state.eventName,
                eventDate = state.eventDate,
                eventTime = state.eventTime,
                seat = state.seat
            )

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Detalhes do Pedido",
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            CancelInfoRow(label = "Evento", value = state.eventName)
            CancelInfoRow(label = "Valor Original", value = state.originalAmount)
            CancelInfoRow(
                label = "Taxa de Cancelamento",
                value = state.cancelFee,
                valueColor = OrangePrimary,
                showDivider = false
            )

            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(TextPrimary)
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Reembolso Total",
                        color = ScreenBackground,
                        fontSize = 14.sp
                    )
                    Text(
                        text = state.refundAmount,
                        color = ScreenBackground,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Motivo: ${state.selectedReason.label}",
                color = TextSecondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Bottom sheet de confirmação
    if (showConfirmSheet) {
        CancelConfirmationSheet(
            refundAmount = state.refundAmount,
            onConfirm = {
                showConfirmSheet = false
                onConfirmCancelClick()
            },
            onKeepTicket = { showConfirmSheet = false },
            onDismiss = { showConfirmSheet = false }
        )
    }
}
