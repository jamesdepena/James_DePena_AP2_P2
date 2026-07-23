package edu.ucne.james_depena_ap2_p2.presentation.model.list

import edu.ucne.james_depena_ap2_p2.domain.model.Gasto

data class ListGastoUiState(
    val isLoading: Boolean = false,
    val gastos: List<Gasto> = emptyList(),
    val error: String? = null
) {
    val count: Int get() = gastos.size
    val total: Double get() = gastos.sumOf { it.monto }
}