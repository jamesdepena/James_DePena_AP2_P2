package edu.ucne.james_depena_ap2_p2.presentation.model.edit

sealed interface EditGastoUiEvent {
    data class Load(val id: Int?) : EditGastoUiEvent
    data class SuplidorChanged(val value: String) : EditGastoUiEvent
    data class NcfChanged(val value: String) : EditGastoUiEvent
    data class ItbisChanged(val value: String) : EditGastoUiEvent
    data class MontoChanged(val value: String) : EditGastoUiEvent
    data class FechaChanged(val value: String) : EditGastoUiEvent
    data object Save : EditGastoUiEvent
    data object ConsumeSaved : EditGastoUiEvent
}