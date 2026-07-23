package edu.ucne.james_depena_ap2_p2.data.mapper

import edu.ucne.james_depena_ap2_p2.data.remote.dto.GastoRequest
import edu.ucne.james_depena_ap2_p2.data.remote.dto.GastoResponse
import edu.ucne.james_depena_ap2_p2.domain.model.Gasto

fun GastoResponse.toDomain() = Gasto(
    gastoId = gastoId,
    fecha = fecha,
    suplidor = suplidor,
    ncf = ncf,
    itbis = itbis,
    monto = monto
)

fun Gasto.toRequest() = GastoRequest(
    fecha = fecha,
    suplidor = suplidor,
    ncf = ncf,
    itbis = itbis,
    monto = monto
)