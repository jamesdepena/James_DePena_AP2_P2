package edu.ucne.james_depena_ap2_p2.domain.usecase

import edu.ucne.james_depena_ap2_p2.domain.model.Gasto
import edu.ucne.james_depena_ap2_p2.domain.repository.GastoRepository
import javax.inject.Inject

class SaveGastoUseCase @Inject constructor(
    private val repository: GastoRepository
) {
    operator fun invoke(gasto: Gasto) =
        if (gasto.gastoId == null || gasto.gastoId == 0) {
            repository.createGasto(gasto)
        } else {
            repository.updateGasto(gasto.gastoId, gasto)
        }
}