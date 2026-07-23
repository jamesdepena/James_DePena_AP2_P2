package edu.ucne.james_depena_ap2_p2.domain.usecase

import jakarta.inject.Inject

data class ValidationResult(
    val isValid: Boolean = false,
    val errorMsg: String? = null
)

class GastoValidations @Inject constructor() {

    fun validateSuplidor(suplidor: String): ValidationResult {
        if (suplidor.isBlank()) {
            return ValidationResult(false, "El suplidor no puede estar vacío.")
        }
        return ValidationResult(true)
    }

    fun validateMonto(monto: Double): ValidationResult {
        if (monto <= 0.0) {
            return ValidationResult(false, "El monto debe ser mayor que 0.0.")
        }
        return ValidationResult(true)
    }
}