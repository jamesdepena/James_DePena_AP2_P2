package edu.ucne.james_depena_ap2_p2.data.remote.dto

import edu.ucne.james_depena_ap2_p2.domain.model.Gasto

data class GastoResponse(
    val gastoId: Int,
    val fecha: String,
    val suplidor: String,
    val ncf: String,
    val itbis: Double,
    val monto: Double
)
