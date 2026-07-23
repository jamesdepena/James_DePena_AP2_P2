package edu.ucne.james_depena_ap2_p2.presentation.model.edit

data class EditGastoUiState(
    val gastoId: Int? = null,
    val fecha: String = "",
    val suplidor: String = "",
    val ncf: String = "",
    val itbis: String = "",
    val monto: String = "",

    val suplidorError: String? = null,
    val montoError: String? = null,

    val isNew: Boolean = true,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
    val saved: Boolean = false
)