package com.manez.elsat2.cache.repository

import com.manez.elsat2.cache.Contribuyente
import com.manez.elsat2.cache.Estado
import com.manez.elsat2.cache.Municipio
import kotlinx.coroutines.flow.Flow

interface EstadoRepository {
    fun getAllEstados(): Flow<List<Estado>>
    suspend fun getEstadoById(id: Long): Estado?
}

interface MunicipioRepository {
    fun getMunicipiosByEstado(estadoId: Long): Flow<List<Municipio>>
    suspend fun getMunicipioById(id: Long): Municipio?
}

interface ContribuyenteRepository {
    fun getAllContribuyentes(): Flow<List<Contribuyente>>
    fun searchContribuyentes(query: String): Flow<List<Contribuyente>>
    suspend fun getContribuyenteById(id: Long): Contribuyente?
    suspend fun getContribuyenteByRfc(rfc: String): Contribuyente?
    suspend fun insertContribuyente(contribuyente: Contribuyente): Long
    suspend fun updateContribuyente(contribuyente: Contribuyente)
    suspend fun deleteContribuyente(id: Long)
    suspend fun countContribuyentes(): Long
}
