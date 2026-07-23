package edu.ucne.james_depena_ap2_p2.presentation.model.list

sealed interface ListGastoUiEvent {
    data object Load : ListGastoUiEvent
}