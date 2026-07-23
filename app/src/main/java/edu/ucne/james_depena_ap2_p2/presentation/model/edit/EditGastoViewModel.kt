package edu.ucne.james_depena_ap2_p2.presentation.model.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.james_depena_ap2_p2.data.remote.Resource
import edu.ucne.james_depena_ap2_p2.domain.model.Gasto
import edu.ucne.james_depena_ap2_p2.domain.usecase.GastoValidations
import edu.ucne.james_depena_ap2_p2.domain.usecase.GetGastoByIdUseCase
import edu.ucne.james_depena_ap2_p2.domain.usecase.SaveGastoUseCase
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@HiltViewModel
class EditGastoViewModel @Inject constructor(
    private val gastoValidations: GastoValidations,
    private val getGastoByIdUseCase: GetGastoByIdUseCase,
    private val saveGastoUseCase: SaveGastoUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(EditGastoUiState())
    val state: StateFlow<EditGastoUiState> = _state.asStateFlow()

    private fun validateSuplidor(suplidor: String) {
        viewModelScope.launch {
            _state.update { it.copy(suplidorError = gastoValidations.validateSuplidor(suplidor).errorMsg) }
        }
    }

    private fun validateMonto(monto: Double) {
        viewModelScope.launch {
            _state.update { it.copy(montoError = gastoValidations.validateMonto(monto).errorMsg) }
        }
    }

    fun onEvent(event: EditGastoUiEvent) {
        when (event) {
            is EditGastoUiEvent.Load -> onLoad(event.id)
            is EditGastoUiEvent.SuplidorChanged -> {
                _state.update { it.copy(suplidor = event.value, suplidorError = null) }
                validateSuplidor(event.value)
            }
            is EditGastoUiEvent.NcfChanged -> {
                _state.update { it.copy(ncf = event.value) }
            }
            is EditGastoUiEvent.ItbisChanged -> {
                _state.update { it.copy(itbis = event.value) }
            }
            is EditGastoUiEvent.MontoChanged -> {
                _state.update { it.copy(monto = event.value, montoError = null) }
                validateMonto(event.value.toDoubleOrNull() ?: 0.0)
            }
            is EditGastoUiEvent.FechaChanged -> {
                _state.update { it.copy(fecha = event.value) }
            }
            EditGastoUiEvent.Save -> onSave()
            EditGastoUiEvent.ConsumeSaved -> {
                _state.update { it.copy(saved = false) }
            }
        }
    }

    private fun onLoad(id: Int?) {
        if (id == null || id == 0) {
            _state.update {
                EditGastoUiState(
                    isNew = true,
                    fecha = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
                        .format(Date())
                )
            }
            return
        }

        _state.update { EditGastoUiState(isLoading = true) }

        viewModelScope.launch {
            getGastoByIdUseCase(id).collect { result ->
                when (result) {
                    is Resource.Loading -> _state.update { it.copy(isLoading = true) }
                    is Resource.Success -> {
                        val item = result.data
                        if (item != null) {
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    isNew = false,
                                    gastoId = item.gastoId,
                                    fecha = item.fecha,
                                    suplidor = item.suplidor,
                                    ncf = item.ncf,
                                    itbis = item.itbis.toString(),
                                    monto = item.monto.toString()
                                )
                            }
                        }
                    }
                    is Resource.Error -> _state.update { it.copy(isLoading = false, error = result.message) }
                }
            }
        }
    }

    private fun onSave() {
        val suplidorValidation = gastoValidations.validateSuplidor(_state.value.suplidor)
        val montoValidation = gastoValidations.validateMonto(_state.value.monto.toDoubleOrNull() ?: 0.0)

        if (!suplidorValidation.isValid || !montoValidation.isValid) {
            _state.update {
                it.copy(
                    suplidorError = suplidorValidation.errorMsg,
                    montoError = montoValidation.errorMsg
                )
            }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isSaving = true) }
            try {
                val gasto = Gasto(
                    gastoId = _state.value.gastoId,
                    fecha = _state.value.fecha,
                    suplidor = _state.value.suplidor,
                    ncf = _state.value.ncf,
                    itbis = _state.value.itbis.toDoubleOrNull() ?: 0.0,
                    monto = _state.value.monto.toDoubleOrNull() ?: 0.0
                )

                saveGastoUseCase(gasto).collect { result ->
                    when (result) {
                        is Resource.Loading -> Unit
                        is Resource.Success -> _state.update { it.copy(isSaving = false, saved = true) }
                        is Resource.Error -> _state.update { it.copy(isSaving = false, error = result.message) }
                    }
                }
            } catch (e: Exception) {
                _state.update { it.copy(isSaving = false, error = e.message) }
            }
        }
    }
}