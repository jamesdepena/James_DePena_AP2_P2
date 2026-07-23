package edu.ucne.james_depena_ap2_p2.data.repository

import edu.ucne.james_depena_ap2_p2.data.mapper.toDomain
import edu.ucne.james_depena_ap2_p2.data.mapper.toRequest
import edu.ucne.james_depena_ap2_p2.data.remote.Resource
import edu.ucne.james_depena_ap2_p2.data.remote.remotedatasource.GastoRemoteDataSource
import edu.ucne.james_depena_ap2_p2.domain.model.Gasto
import edu.ucne.james_depena_ap2_p2.domain.repository.GastoRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GastoRepositoryImpl @Inject constructor(
    private val remoteDataSource: GastoRemoteDataSource
): GastoRepository {

    override fun getGastos(): Flow<Resource<List<Gasto>>> = flow {
        emit(Resource.Loading())
        remoteDataSource.getGastos().onSuccess { gastos ->
            emit(Resource.Success(gastos.map { it.toDomain() }))
        }.onFailure {
            emit(Resource.Error(it.message ?: "Error desconocido"))
        }
    }

    override fun getGastoById(id: Int): Flow<Resource<Gasto>> = flow {
        emit(Resource.Loading())
        remoteDataSource.getGastoById(id).onSuccess {
            emit(Resource.Success(it.toDomain()))
        }.onFailure {
            emit(Resource.Error(it.message ?: "Error desconocido"))
        }
    }

    override fun createGasto(gasto: Gasto): Flow<Resource<Gasto>> = flow {
        emit(Resource.Loading())
        val request = gasto.toRequest()
        remoteDataSource.createGasto(request).onSuccess {
            emit(Resource.Success(it.toDomain()))
        }.onFailure {
            emit(Resource.Error(it.message ?: "Error desconocido"))
        }
    }

    override fun updateGasto(id: Int, gasto: Gasto): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading())
        val request = gasto.toRequest()
        remoteDataSource.updateGasto(id, request).onSuccess {
            emit(Resource.Success(Unit))
        }.onFailure {
            emit(Resource.Error(it.message ?: "Error desconocido"))
        }
    }
}