package com.manez.elsat2.cache.querys

import app.cash.sqldelight.Query
import app.cash.sqldelight.TransacterImpl
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlCursor
import app.cash.sqldelight.db.SqlDriver
import com.manez.elsat2.cache.functions.GetAllContribuyentes
import com.manez.elsat2.cache.functions.GetContribuyenteById
import com.manez.elsat2.cache.functions.GetContribuyenteByRfc
import com.manez.elsat2.cache.functions.SearchContribuyentes
import com.manez.elsat2.cache.pojos.CountByTipo

public class ContribuyenteQueries(
    driver: SqlDriver,
) : TransacterImpl(driver) {
    public fun <T : Any> getAllContribuyentes(mapper: (
        id: Long,
        rfc: String,
        tipoPersona: String,
        nombre: String?,
        apellidoPaterno: String?,
        apellidoMaterno: String?,
        razonSocial: String?,
        calle: String,
        numeroExterior: String,
        numeroInterior: String?,
        colonia: String,
        codigoPostal: String,
        municipioId: Long,
        estadoId: Long,
        telefono: String?,
        correoElectronico: String,
        regimenFiscal: String,
        actividadEconomica: String,
        estatus: String,
        fechaAlta: String,
        estadoNombre: String,
        municipioNombre: String,
    ) -> T): Query<T> = Query(1_058_571_863, arrayOf("Contribuyente", "Estado", "Municipio"), driver,
        "Contribuyente.sq", "getAllContribuyentes", """
  |SELECT
  |    c.id, c.rfc, c.tipoPersona, c.nombre, c.apellidoPaterno, c.apellidoMaterno, c.razonSocial, c.calle, c.numeroExterior, c.numeroInterior, c.colonia, c.codigoPostal, c.municipioId, c.estadoId, c.telefono, c.correoElectronico, c.regimenFiscal, c.actividadEconomica, c.estatus, c.fechaAlta,
  |    e.nombre AS estadoNombre,
  |    m.nombre AS municipioNombre
  |FROM Contribuyente c
  |INNER JOIN Estado e ON c.estadoId = e.id
  |INNER JOIN Municipio m ON c.municipioId = m.id
  |ORDER BY c.id DESC
  """.trimMargin()) { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!,
            cursor.getString(3),
            cursor.getString(4),
            cursor.getString(5),
            cursor.getString(6),
            cursor.getString(7)!!,
            cursor.getString(8)!!,
            cursor.getString(9),
            cursor.getString(10)!!,
            cursor.getString(11)!!,
            cursor.getLong(12)!!,
            cursor.getLong(13)!!,
            cursor.getString(14),
            cursor.getString(15)!!,
            cursor.getString(16)!!,
            cursor.getString(17)!!,
            cursor.getString(18)!!,
            cursor.getString(19)!!,
            cursor.getString(20)!!,
            cursor.getString(21)!!
        )
    }

    public fun getAllContribuyentes(): Query<GetAllContribuyentes> = getAllContribuyentes { id, rfc,
                                                                                            tipoPersona, nombre, apellidoPaterno, apellidoMaterno, razonSocial, calle, numeroExterior,
                                                                                            numeroInterior, colonia, codigoPostal, municipioId, estadoId, telefono, correoElectronico,
                                                                                            regimenFiscal, actividadEconomica, estatus, fechaAlta, estadoNombre, municipioNombre ->
        GetAllContribuyentes(
            id,
            rfc,
            tipoPersona,
            nombre,
            apellidoPaterno,
            apellidoMaterno,
            razonSocial,
            calle,
            numeroExterior,
            numeroInterior,
            colonia,
            codigoPostal,
            municipioId,
            estadoId,
            telefono,
            correoElectronico,
            regimenFiscal,
            actividadEconomica,
            estatus,
            fechaAlta,
            estadoNombre,
            municipioNombre
        )
    }

    public fun <T : Any> getContribuyenteById(id: Long, mapper: (
        id: Long,
        rfc: String,
        tipoPersona: String,
        nombre: String?,
        apellidoPaterno: String?,
        apellidoMaterno: String?,
        razonSocial: String?,
        calle: String,
        numeroExterior: String,
        numeroInterior: String?,
        colonia: String,
        codigoPostal: String,
        municipioId: Long,
        estadoId: Long,
        telefono: String?,
        correoElectronico: String,
        regimenFiscal: String,
        actividadEconomica: String,
        estatus: String,
        fechaAlta: String,
        estadoNombre: String,
        municipioNombre: String,
    ) -> T): Query<T> = GetContribuyenteByIdQuery(id) { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!,
            cursor.getString(3),
            cursor.getString(4),
            cursor.getString(5),
            cursor.getString(6),
            cursor.getString(7)!!,
            cursor.getString(8)!!,
            cursor.getString(9),
            cursor.getString(10)!!,
            cursor.getString(11)!!,
            cursor.getLong(12)!!,
            cursor.getLong(13)!!,
            cursor.getString(14),
            cursor.getString(15)!!,
            cursor.getString(16)!!,
            cursor.getString(17)!!,
            cursor.getString(18)!!,
            cursor.getString(19)!!,
            cursor.getString(20)!!,
            cursor.getString(21)!!
        )
    }

    public fun getContribuyenteById(id: Long): Query<GetContribuyenteById> =
        getContribuyenteById(id) { id_, rfc, tipoPersona, nombre, apellidoPaterno, apellidoMaterno,
                                   razonSocial, calle, numeroExterior, numeroInterior, colonia, codigoPostal, municipioId,
                                   estadoId, telefono, correoElectronico, regimenFiscal, actividadEconomica, estatus, fechaAlta,
                                   estadoNombre, municipioNombre ->
            GetContribuyenteById(
                id_,
                rfc,
                tipoPersona,
                nombre,
                apellidoPaterno,
                apellidoMaterno,
                razonSocial,
                calle,
                numeroExterior,
                numeroInterior,
                colonia,
                codigoPostal,
                municipioId,
                estadoId,
                telefono,
                correoElectronico,
                regimenFiscal,
                actividadEconomica,
                estatus,
                fechaAlta,
                estadoNombre,
                municipioNombre
            )
        }

    public fun <T : Any> getContribuyenteByRfc(rfc: String, mapper: (
        id: Long,
        rfc: String,
        tipoPersona: String,
        nombre: String?,
        apellidoPaterno: String?,
        apellidoMaterno: String?,
        razonSocial: String?,
        calle: String,
        numeroExterior: String,
        numeroInterior: String?,
        colonia: String,
        codigoPostal: String,
        municipioId: Long,
        estadoId: Long,
        telefono: String?,
        correoElectronico: String,
        regimenFiscal: String,
        actividadEconomica: String,
        estatus: String,
        fechaAlta: String,
        estadoNombre: String,
        municipioNombre: String,
    ) -> T): Query<T> = GetContribuyenteByRfcQuery(rfc) { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!,
            cursor.getString(3),
            cursor.getString(4),
            cursor.getString(5),
            cursor.getString(6),
            cursor.getString(7)!!,
            cursor.getString(8)!!,
            cursor.getString(9),
            cursor.getString(10)!!,
            cursor.getString(11)!!,
            cursor.getLong(12)!!,
            cursor.getLong(13)!!,
            cursor.getString(14),
            cursor.getString(15)!!,
            cursor.getString(16)!!,
            cursor.getString(17)!!,
            cursor.getString(18)!!,
            cursor.getString(19)!!,
            cursor.getString(20)!!,
            cursor.getString(21)!!
        )
    }

    public fun getContribuyenteByRfc(rfc: String): Query<GetContribuyenteByRfc> =
        getContribuyenteByRfc(rfc) { id, rfc_, tipoPersona, nombre, apellidoPaterno, apellidoMaterno,
                                     razonSocial, calle, numeroExterior, numeroInterior, colonia, codigoPostal, municipioId,
                                     estadoId, telefono, correoElectronico, regimenFiscal, actividadEconomica, estatus, fechaAlta,
                                     estadoNombre, municipioNombre ->
            GetContribuyenteByRfc(
                id,
                rfc_,
                tipoPersona,
                nombre,
                apellidoPaterno,
                apellidoMaterno,
                razonSocial,
                calle,
                numeroExterior,
                numeroInterior,
                colonia,
                codigoPostal,
                municipioId,
                estadoId,
                telefono,
                correoElectronico,
                regimenFiscal,
                actividadEconomica,
                estatus,
                fechaAlta,
                estadoNombre,
                municipioNombre
            )
        }

    public fun <T : Any> searchContribuyentes(query: String, mapper: (
        id: Long,
        rfc: String,
        tipoPersona: String,
        nombre: String?,
        apellidoPaterno: String?,
        apellidoMaterno: String?,
        razonSocial: String?,
        calle: String,
        numeroExterior: String,
        numeroInterior: String?,
        colonia: String,
        codigoPostal: String,
        municipioId: Long,
        estadoId: Long,
        telefono: String?,
        correoElectronico: String,
        regimenFiscal: String,
        actividadEconomica: String,
        estatus: String,
        fechaAlta: String,
        estadoNombre: String,
        municipioNombre: String,
    ) -> T): Query<T> = SearchContribuyentesQuery(query) { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!,
            cursor.getString(3),
            cursor.getString(4),
            cursor.getString(5),
            cursor.getString(6),
            cursor.getString(7)!!,
            cursor.getString(8)!!,
            cursor.getString(9),
            cursor.getString(10)!!,
            cursor.getString(11)!!,
            cursor.getLong(12)!!,
            cursor.getLong(13)!!,
            cursor.getString(14),
            cursor.getString(15)!!,
            cursor.getString(16)!!,
            cursor.getString(17)!!,
            cursor.getString(18)!!,
            cursor.getString(19)!!,
            cursor.getString(20)!!,
            cursor.getString(21)!!
        )
    }

    public fun searchContribuyentes(query: String): Query<SearchContribuyentes> =
        searchContribuyentes(query) { id, rfc, tipoPersona, nombre, apellidoPaterno, apellidoMaterno,
                                      razonSocial, calle, numeroExterior, numeroInterior, colonia, codigoPostal, municipioId,
                                      estadoId, telefono, correoElectronico, regimenFiscal, actividadEconomica, estatus, fechaAlta,
                                      estadoNombre, municipioNombre ->
            SearchContribuyentes(
                id,
                rfc,
                tipoPersona,
                nombre,
                apellidoPaterno,
                apellidoMaterno,
                razonSocial,
                calle,
                numeroExterior,
                numeroInterior,
                colonia,
                codigoPostal,
                municipioId,
                estadoId,
                telefono,
                correoElectronico,
                regimenFiscal,
                actividadEconomica,
                estatus,
                fechaAlta,
                estadoNombre,
                municipioNombre
            )
        }

    public fun countContribuyentes(): Query<Long> = Query(-1_810_160_165, arrayOf("Contribuyente"),
        driver, "Contribuyente.sq", "countContribuyentes", "SELECT COUNT(*) FROM Contribuyente") {
            cursor ->
        cursor.getLong(0)!!
    }

    public fun <T : Any> countByTipo(mapper: (tipoPersona: String, total: Long) -> T): Query<T> =
        Query(-619_194_102, arrayOf("Contribuyente"), driver, "Contribuyente.sq", "countByTipo",
            "SELECT tipoPersona, COUNT(*) AS total FROM Contribuyente GROUP BY tipoPersona") { cursor ->
            mapper(
                cursor.getString(0)!!,
                cursor.getLong(1)!!
            )
        }

    public fun countByTipo(): Query<CountByTipo> = countByTipo { tipoPersona, total ->
        CountByTipo(
            tipoPersona,
            total
        )
    }

    public fun insertContribuyente(
        rfc: String,
        tipoPersona: String,
        nombre: String?,
        apellidoPaterno: String?,
        apellidoMaterno: String?,
        razonSocial: String?,
        calle: String,
        numeroExterior: String,
        numeroInterior: String?,
        colonia: String,
        codigoPostal: String,
        municipioId: Long,
        estadoId: Long,
        telefono: String?,
        correoElectronico: String,
        regimenFiscal: String,
        actividadEconomica: String,
        estatus: String,
        fechaAlta: String,
    ) {
        driver.execute(686_752_782, """
        |INSERT INTO Contribuyente(
        |    rfc, tipoPersona, nombre, apellidoPaterno, apellidoMaterno,
        |    razonSocial, calle, numeroExterior, numeroInterior,
        |    colonia, codigoPostal, municipioId, estadoId,
        |    telefono, correoElectronico, regimenFiscal,
        |    actividadEconomica, estatus, fechaAlta
        |) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """.trimMargin(), 19) {
            bindString(0, rfc)
            bindString(1, tipoPersona)
            bindString(2, nombre)
            bindString(3, apellidoPaterno)
            bindString(4, apellidoMaterno)
            bindString(5, razonSocial)
            bindString(6, calle)
            bindString(7, numeroExterior)
            bindString(8, numeroInterior)
            bindString(9, colonia)
            bindString(10, codigoPostal)
            bindLong(11, municipioId)
            bindLong(12, estadoId)
            bindString(13, telefono)
            bindString(14, correoElectronico)
            bindString(15, regimenFiscal)
            bindString(16, actividadEconomica)
            bindString(17, estatus)
            bindString(18, fechaAlta)
        }
        notifyQueries(686_752_782) { emit ->
            emit("Contribuyente")
        }
    }

    public fun updateContribuyente(
        tipoPersona: String,
        nombre: String?,
        apellidoPaterno: String?,
        apellidoMaterno: String?,
        razonSocial: String?,
        calle: String,
        numeroExterior: String,
        numeroInterior: String?,
        colonia: String,
        codigoPostal: String,
        municipioId: Long,
        estadoId: Long,
        telefono: String?,
        correoElectronico: String,
        regimenFiscal: String,
        actividadEconomica: String,
        estatus: String,
        id: Long,
    ) {
        driver.execute(-1_920_210_946, """
        |UPDATE Contribuyente SET
        |    tipoPersona = ?,
        |    nombre = ?,
        |    apellidoPaterno = ?,
        |    apellidoMaterno = ?,
        |    razonSocial = ?,
        |    calle = ?,
        |    numeroExterior = ?,
        |    numeroInterior = ?,
        |    colonia = ?,
        |    codigoPostal = ?,
        |    municipioId = ?,
        |    estadoId = ?,
        |    telefono = ?,
        |    correoElectronico = ?,
        |    regimenFiscal = ?,
        |    actividadEconomica = ?,
        |    estatus = ?
        |WHERE id = ?
        """.trimMargin(), 18) {
            bindString(0, tipoPersona)
            bindString(1, nombre)
            bindString(2, apellidoPaterno)
            bindString(3, apellidoMaterno)
            bindString(4, razonSocial)
            bindString(5, calle)
            bindString(6, numeroExterior)
            bindString(7, numeroInterior)
            bindString(8, colonia)
            bindString(9, codigoPostal)
            bindLong(10, municipioId)
            bindLong(11, estadoId)
            bindString(12, telefono)
            bindString(13, correoElectronico)
            bindString(14, regimenFiscal)
            bindString(15, actividadEconomica)
            bindString(16, estatus)
            bindLong(17, id)
        }
        notifyQueries(-1_920_210_946) { emit ->
            emit("Contribuyente")
        }
    }

    public fun deleteContribuyente(id: Long) {
        driver.execute(2_123_176_540, """DELETE FROM Contribuyente WHERE id = ?""", 1) {
            bindLong(0, id)
        }
        notifyQueries(2_123_176_540) { emit ->
            emit("Contribuyente")
        }
    }

    private inner class GetContribuyenteByIdQuery<out T : Any>(
        public val id: Long,
        mapper: (SqlCursor) -> T,
    ) : Query<T>(mapper) {
        override fun addListener(listener: Query.Listener) {
            driver.addListener("Contribuyente", "Estado", "Municipio", listener = listener)
        }

        override fun removeListener(listener: Query.Listener) {
            driver.removeListener("Contribuyente", "Estado", "Municipio", listener = listener)
        }

        override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
            driver.executeQuery(2_133_298_723, """
    |SELECT
    |    c.id, c.rfc, c.tipoPersona, c.nombre, c.apellidoPaterno, c.apellidoMaterno, c.razonSocial, c.calle, c.numeroExterior, c.numeroInterior, c.colonia, c.codigoPostal, c.municipioId, c.estadoId, c.telefono, c.correoElectronico, c.regimenFiscal, c.actividadEconomica, c.estatus, c.fechaAlta,
    |    e.nombre AS estadoNombre,
    |    m.nombre AS municipioNombre
    |FROM Contribuyente c
    |INNER JOIN Estado e ON c.estadoId = e.id
    |INNER JOIN Municipio m ON c.municipioId = m.id
    |WHERE c.id = ?
    """.trimMargin(), mapper, 1) {
                bindLong(0, id)
            }

        override fun toString(): String = "Contribuyente.sq:getContribuyenteById"
    }

    private inner class GetContribuyenteByRfcQuery<out T : Any>(
        public val rfc: String,
        mapper: (SqlCursor) -> T,
    ) : Query<T>(mapper) {
        override fun addListener(listener: Query.Listener) {
            driver.addListener("Contribuyente", "Estado", "Municipio", listener = listener)
        }

        override fun removeListener(listener: Query.Listener) {
            driver.removeListener("Contribuyente", "Estado", "Municipio", listener = listener)
        }

        override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
            driver.executeQuery(1_707_759_783, """
    |SELECT
    |    c.id, c.rfc, c.tipoPersona, c.nombre, c.apellidoPaterno, c.apellidoMaterno, c.razonSocial, c.calle, c.numeroExterior, c.numeroInterior, c.colonia, c.codigoPostal, c.municipioId, c.estadoId, c.telefono, c.correoElectronico, c.regimenFiscal, c.actividadEconomica, c.estatus, c.fechaAlta,
    |    e.nombre AS estadoNombre,
    |    m.nombre AS municipioNombre
    |FROM Contribuyente c
    |INNER JOIN Estado e ON c.estadoId = e.id
    |INNER JOIN Municipio m ON c.municipioId = m.id
    |WHERE c.rfc = ?
    """.trimMargin(), mapper, 1) {
                bindString(0, rfc)
            }

        override fun toString(): String = "Contribuyente.sq:getContribuyenteByRfc"
    }

    private inner class SearchContribuyentesQuery<out T : Any>(
        public val query: String,
        mapper: (SqlCursor) -> T,
    ) : Query<T>(mapper) {
        override fun addListener(listener: Query.Listener) {
            driver.addListener("Contribuyente", "Estado", "Municipio", listener = listener)
        }

        override fun removeListener(listener: Query.Listener) {
            driver.removeListener("Contribuyente", "Estado", "Municipio", listener = listener)
        }

        override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
            driver.executeQuery(-1_630_547_244, """
    |SELECT
    |    c.id, c.rfc, c.tipoPersona, c.nombre, c.apellidoPaterno, c.apellidoMaterno, c.razonSocial, c.calle, c.numeroExterior, c.numeroInterior, c.colonia, c.codigoPostal, c.municipioId, c.estadoId, c.telefono, c.correoElectronico, c.regimenFiscal, c.actividadEconomica, c.estatus, c.fechaAlta,
    |    e.nombre AS estadoNombre,
    |    m.nombre AS municipioNombre
    |FROM Contribuyente c
    |INNER JOIN Estado e ON c.estadoId = e.id
    |INNER JOIN Municipio m ON c.municipioId = m.id
    |WHERE c.rfc LIKE '%' || ? || '%'
    |   OR c.nombre LIKE '%' || ? || '%'
    |   OR c.apellidoPaterno LIKE '%' || ? || '%'
    |   OR c.razonSocial LIKE '%' || ? || '%'
    |ORDER BY c.id DESC
    """.trimMargin(), mapper, 4) {
                bindString(0, query)
                bindString(1, query)
                bindString(2, query)
                bindString(3, query)
            }

        override fun toString(): String = "Contribuyente.sq:searchContribuyentes"
    }
}
