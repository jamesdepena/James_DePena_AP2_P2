package edu.ucne.james_depena_ap2_p2.presentation.model.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import edu.ucne.james_depena_ap2_p2.domain.model.Gasto
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListGastoScreen(
    viewModel: ListGastoViewModel = hiltViewModel(),
    onAddGasto: () -> Unit,
    onGastoClick: (Int) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(ListGastoUiEvent.Load)
    }

    ListGastoBodyScreen(
        state = state,
        onAddGasto = onAddGasto,
        onGastoClick = onGastoClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListGastoBodyScreen(
    state: ListGastoUiState,
    onAddGasto: () -> Unit,
    onGastoClick: (Int) -> Unit
) {
    val formatoMoneda = NumberFormat.getNumberInstance(Locale.US).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Gastos") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddGasto) {
                Icon(Icons.Default.Add, contentDescription = "Agregar gasto")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (state.isLoading) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            if (state.error != null) {
                Text(
                    text = state.error,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.CenterHorizontally)
                )
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.gastos) { gasto ->
                    GastoItem(
                        gasto = gasto,
                        onClick = { gasto.gastoId?.let { onGastoClick(it) } }
                    )
                }
            }

            HorizontalDivider()

            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .padding(top = 4.dp, bottom = 88.dp),
            ) {
                Text(
                    text = "Cantidad de gastos: ${state.count}",
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Total: RD$${formatoMoneda.format(state.total)}",
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

@Composable
fun GastoItem(
    gasto: Gasto,
    onClick: () -> Unit
) {
    val formatoMoneda = NumberFormat.getNumberInstance(Locale.US).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            ) {
                Text(
                    text = "#${gasto.gastoId} - ${gasto.suplidor}",
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                )
                Text(
                    text = gasto.fecha,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                )
            }
            Text(
                text = "RD$${formatoMoneda.format(gasto.monto)}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListGastoBodyScreenPreview() {
    val sample = listOf(
        Gasto(gastoId = 1, fecha = "2026-07-22T00:00:00", suplidor = "Supermercado Jumbo", ncf = "ABC200", itbis = 200.80, monto = 1200.50)
    )
    MaterialTheme {
        Surface {
            ListGastoBodyScreen(
                state = ListGastoUiState(gastos = sample),
                onAddGasto = {},
                onGastoClick = {}
            )
        }
    }
}