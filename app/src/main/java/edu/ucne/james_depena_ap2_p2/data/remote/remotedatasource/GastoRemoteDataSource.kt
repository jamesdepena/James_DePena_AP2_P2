package edu.ucne.james_depena_ap2_p2.data.remote.remotedatasource

import edu.ucne.james_depena_ap2_p2.data.remote.GastoApi
import edu.ucne.james_depena_ap2_p2.data.remote.dto.GastoRequest
import edu.ucne.james_depena_ap2_p2.data.remote.dto.GastoResponse
import jakarta.inject.Inject
import retrofit2.HttpException

class GastoRemoteDataSource @Inject constructor(
    private val api: GastoApi
) {
    suspend fun getGastos(): Result<List<GastoResponse>> {
        return try {
            val response = api.getGastos()
            if (!response.isSuccessful) {
                return Result.failure(Exception("Error de red ${response.code()}"))
            }
            Result.success(response.body() ?: emptyList())
        } catch (e: HttpException) {
            Result.failure(Exception("Error de servidor", e))
        } catch (e: Exception) {
            Result.failure(Exception("Error desconocido", e))
        }
    }

    suspend fun getGastoById(id: Int): Result<GastoResponse> {
        return try {
            val response = api.getGastoById(id)
            if (!response.isSuccessful) {
                return Result.failure(Exception("Error de red ${response.code()}"))
            }
            Result.success(response.body()!!)
        } catch (e: HttpException) {
            Result.failure(Exception("Error de servidor", e))
        } catch (e: Exception) {
            Result.failure(Exception("Error desconocido", e))
        }
    }

    suspend fun createGasto(request: GastoRequest): Result<GastoResponse> {
        return try {
            val response = api.createGasto(request)
            if (!response.isSuccessful) {
                return Result.failure(Exception("Error de red ${response.code()}"))
            }
            Result.success(response.body()!!)
        } catch (e: HttpException) {
            Result.failure(Exception("Error de servidor", e))
        } catch (e: Exception) {
            Result.failure(Exception("Error desconocido", e))
        }
    }

    suspend fun updateGasto(id: Int, request: GastoRequest): Result<Unit> {
        return try {
            val response = api.updateGasto(id, request)
            if (!response.isSuccessful) {
                return Result.failure(Exception("Error de red ${response.code()}"))
            }
            Result.success(Unit)
        } catch (e: HttpException) {
            Result.failure(Exception("Error de servidor", e))
        } catch (e: Exception) {
            Result.failure(Exception("Error desconocido", e))
        }
    }
}