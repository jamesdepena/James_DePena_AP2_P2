package edu.ucne.james_depena_ap2_p2.data.remote

import edu.ucne.james_depena_ap2_p2.data.remote.dto.GastoRequest
import edu.ucne.james_depena_ap2_p2.data.remote.dto.GastoResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface GastoApi {

    @GET("Gastos")
    suspend fun getGastos(): Response<List<GastoResponse>>

    @GET("Gastos/{id}")
    suspend fun getGastoById(
        @Path("id") id: Int
    ): Response<GastoResponse>

    @POST("Gastos")
    suspend fun createGasto(
        @Body request: GastoRequest
    ): Response<GastoResponse>

    @PUT("Gastos/{id}")
    suspend fun updateGasto(
        @Path("id") id: Int,
        @Body request: GastoRequest
    ): Response<Unit>
}