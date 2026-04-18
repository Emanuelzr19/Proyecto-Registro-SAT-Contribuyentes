package com.manez.elsat2.cache

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.manez.elsat2.cache.repository.ContribuyenteRepository
import com.manez.elsat2.cache.repository.EstadoRepository
import com.manez.elsat2.cache.repository.MunicipioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class EstadoRepositoryImpl(private val db: SATDatabase) : EstadoRepository {
    override fun getAllEstados(): Flow<List<Estado>> =
        db.estadoQueries.getAllEstados().asFlow().mapToList(Dispatchers.IO)
            .map { list -> list.map { Estado(it.id, it.clave, it.nombre) } }

    override suspend fun getEstadoById(id: Long): Estado? = withContext(Dispatchers.IO) {
        db.estadoQueries.getEstadoById(id).executeAsOneOrNull()
            ?.let { Estado(it.id, it.clave, it.nombre) }
    }
}

class MunicipioRepositoryImpl(private val db: SATDatabase) : MunicipioRepository {
    override fun getMunicipiosByEstado(estadoId: Long): Flow<List<Municipio>> =
        db.municipioQueries.getMunicipiosByEstado(estadoId).asFlow().mapToList(Dispatchers.IO)
            .map { list -> list.map { Municipio(it.id, it.clave, it.nombre, it.estadoId) } }

    override suspend fun getMunicipioById(id: Long): Municipio? = withContext(Dispatchers.IO) {
        db.municipioQueries.getMunicipioById(id).executeAsOneOrNull()
            ?.let { Municipio(it.id, it.clave, it.nombre, it.estadoId) }
    }
}

class ContribuyenteRepositoryImpl(private val db: SATDatabase) : ContribuyenteRepository {

    override fun getAllContribuyentes(): Flow<List<Contribuyente>> =
        db.contribuyenteQueries.getAllContribuyentes().asFlow().mapToList(Dispatchers.IO)
            .map { list -> list.map { row ->
                Contribuyente(row.id, row.rfc, TipoPersona.valueOf(row.tipoPersona),
                    row.nombre, row.apellidoPaterno, row.apellidoMaterno, row.razonSocial,
                    row.calle, row.numeroExterior, row.numeroInterior, row.colonia,
                    row.codigoPostal, row.municipioId, row.estadoId, row.telefono,
                    row.correoElectronico, row.regimenFiscal, row.actividadEconomica,
                    EstatusContribuyente.valueOf(row.estatus), row.fechaAlta,
                    row.estadoNombre, row.municipioNombre)
            }}

    override fun searchContribuyentes(query: String): Flow<List<Contribuyente>> =
        db.contribuyenteQueries.searchContribuyentes(query).asFlow().mapToList(Dispatchers.IO)
            .map { list -> list.map { row ->
                Contribuyente(row.id, row.rfc, TipoPersona.valueOf(row.tipoPersona),
                    row.nombre, row.apellidoPaterno, row.apellidoMaterno, row.razonSocial,
                    row.calle, row.numeroExterior, row.numeroInterior, row.colonia,
                    row.codigoPostal, row.municipioId, row.estadoId, row.telefono,
                    row.correoElectronico, row.regimenFiscal, row.actividadEconomica,
                    EstatusContribuyente.valueOf(row.estatus), row.fechaAlta,
                    row.estadoNombre, row.municipioNombre)
            }}

    override suspend fun getContribuyenteById(id: Long): Contribuyente? = withContext(Dispatchers.IO) {
        db.contribuyenteQueries.getContribuyenteById(id).executeAsOneOrNull()?.let { row ->
            Contribuyente(row.id, row.rfc, TipoPersona.valueOf(row.tipoPersona),
                row.nombre, row.apellidoPaterno, row.apellidoMaterno, row.razonSocial,
                row.calle, row.numeroExterior, row.numeroInterior, row.colonia,
                row.codigoPostal, row.municipioId, row.estadoId, row.telefono,
                row.correoElectronico, row.regimenFiscal, row.actividadEconomica,
                EstatusContribuyente.valueOf(row.estatus), row.fechaAlta,
                row.estadoNombre, row.municipioNombre)
        }
    }

    override suspend fun getContribuyenteByRfc(rfc: String): Contribuyente? = withContext(Dispatchers.IO) {
        db.contribuyenteQueries.getContribuyenteByRfc(rfc).executeAsOneOrNull()?.let { row ->
            Contribuyente(row.id, row.rfc, TipoPersona.valueOf(row.tipoPersona),
                row.nombre, row.apellidoPaterno, row.apellidoMaterno, row.razonSocial,
                row.calle, row.numeroExterior, row.numeroInterior, row.colonia,
                row.codigoPostal, row.municipioId, row.estadoId, row.telefono,
                row.correoElectronico, row.regimenFiscal, row.actividadEconomica,
                EstatusContribuyente.valueOf(row.estatus), row.fechaAlta,
                row.estadoNombre, row.municipioNombre)
        }
    }

    override suspend fun insertContribuyente(contribuyente: Contribuyente): Long =
        withContext(Dispatchers.IO) {
            db.transactionWithResult {
                db.contribuyenteQueries.insertContribuyente(
                    rfc = contribuyente.rfc,
                    tipoPersona = contribuyente.tipoPersona.name,
                    nombre = contribuyente.nombre,
                    apellidoPaterno = contribuyente.apellidoPaterno,
                    apellidoMaterno = contribuyente.apellidoMaterno,
                    razonSocial = contribuyente.razonSocial,
                    calle = contribuyente.calle,
                    numeroExterior = contribuyente.numeroExterior,
                    numeroInterior = contribuyente.numeroInterior,
                    colonia = contribuyente.colonia,
                    codigoPostal = contribuyente.codigoPostal,
                    municipioId = contribuyente.municipioId,
                    estadoId = contribuyente.estadoId,
                    telefono = contribuyente.telefono,
                    correoElectronico = contribuyente.correoElectronico,
                    regimenFiscal = contribuyente.regimenFiscal,
                    actividadEconomica = contribuyente.actividadEconomica,
                    estatus = contribuyente.estatus.name,
                    fechaAlta = contribuyente.fechaAlta
                )
                db.contribuyenteQueries.getAllContribuyentes().executeAsList().lastOrNull()?.id ?: -1L
            }
        }

    override suspend fun updateContribuyente(contribuyente: Contribuyente) = withContext(Dispatchers.IO) {
        db.contribuyenteQueries.updateContribuyente(
            tipoPersona = contribuyente.tipoPersona.name,
            nombre = contribuyente.nombre,
            apellidoPaterno = contribuyente.apellidoPaterno,
            apellidoMaterno = contribuyente.apellidoMaterno,
            razonSocial = contribuyente.razonSocial,
            calle = contribuyente.calle,
            numeroExterior = contribuyente.numeroExterior,
            numeroInterior = contribuyente.numeroInterior,
            colonia = contribuyente.colonia,
            codigoPostal = contribuyente.codigoPostal,
            municipioId = contribuyente.municipioId,
            estadoId = contribuyente.estadoId,
            telefono = contribuyente.telefono,
            correoElectronico = contribuyente.correoElectronico,
            regimenFiscal = contribuyente.regimenFiscal,
            actividadEconomica = contribuyente.actividadEconomica,
            estatus = contribuyente.estatus.name,
            id = contribuyente.id
        )
    }

    override suspend fun deleteContribuyente(id: Long) = withContext(Dispatchers.IO) {
        db.contribuyenteQueries.deleteContribuyente(id)
    }

    override suspend fun countContribuyentes(): Long = withContext(Dispatchers.IO) {
        db.contribuyenteQueries.countContribuyentes().executeAsOne()
    }
}
