package edu.ucne.james_depena_ap2_p2.presentation.model.edit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun EditGastoScreen(
    gastoId: Int?,
    viewModel: EditGastoViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(gastoId) {
        viewModel.onEvent(EditGastoUiEvent.Load(gastoId))
    }

    LaunchedEffect(state.saved) {
        if (state.saved) {
            onBack()
            viewModel.onEvent(EditGastoUiEvent.ConsumeSaved)
        }
    }

    EditGastoBody(
        state = state,
        onEvent = viewModel::onEvent,
        onBack = onBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditGastoBody(
    state: EditGastoUiState,
    onEvent: (EditGastoUiEvent) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (state.isNew) "Nuevo Gasto" else "Editar Gasto") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(8.dp)
        ) {
            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    OutlinedTextField(
                        value = state.fecha,
                        onValueChange = { onEvent(EditGastoUiEvent.FechaChanged(it)) },
                        label = { Text("Fecha") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = state.suplidor,
                        onValueChange = { onEvent(EditGastoUiEvent.SuplidorChanged(it)) },
                        label = { Text("Suplidor") },
                        isError = state.suplidorError != null,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    state.suplidorError?.let { Text(text = it, color = Color.Red) }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = state.ncf,
                        onValueChange = { onEvent(EditGastoUiEvent.NcfChanged(it)) },
                        label = { Text("NCF") },
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = state.itbis,
                        onValueChange = { onEvent(EditGastoUiEvent.ItbisChanged(it)) },
                        label = { Text("ITBIS") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = state.monto,
                        onValueChange = { onEvent(EditGastoUiEvent.MontoChanged(it)) },
                        label = { Text("Monto") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        isError = state.montoError != null,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    state.montoError?.let { Text(text = it, color = Color.Red) }

                    if (state.error != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = state.error, color = Color.Red)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        OutlinedButton(
                            onClick = { onEvent(EditGastoUiEvent.Save) },
                            enabled = !state.isSaving
                        ) {
                            Icon(Icons.Default.Save, contentDescription = "Guardar")
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Guardar")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EditGastoBodyPreview() {
    EditGastoBody(
        state = EditGastoUiState(suplidor = "Supermercado Bravo"),
        onEvent = {},
        onBack = {}
    )
}