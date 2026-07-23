package edu.ucne.james_depena_ap2_p2.domain.usecase

import edu.ucne.james_depena_ap2_p2.domain.repository.GastoRepository
import jakarta.inject.Inject

class GetGastosUseCase @Inject constructor(
    private val repository: GastoRepository
) {
    operator fun invoke() = repository.getGastos()
}