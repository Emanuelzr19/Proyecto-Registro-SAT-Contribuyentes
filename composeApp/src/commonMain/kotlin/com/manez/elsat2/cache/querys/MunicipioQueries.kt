package com.manez.elsat2.cache.querys

import app.cash.sqldelight.Query
import app.cash.sqldelight.TransacterImpl
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlCursor
import app.cash.sqldelight.db.SqlDriver
import com.manez.elsat2.cache.Municipio

public class MunicipioQueries(
    driver: SqlDriver,
) : TransacterImpl(driver) {
    public fun <T : Any> getAllMunicipios(mapper: (
        id: Long,
        clave: String,
        nombre: String,
        estadoId: Long,
    ) -> T): Query<T> = Query(-23_997_161, arrayOf("Municipio"), driver, "Municipio.sq",
        "getAllMunicipios",
        "SELECT Municipio.id, Municipio.clave, Municipio.nombre, Municipio.estadoId FROM Municipio ORDER BY nombre ASC") {
            cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!,
            cursor.getLong(3)!!
        )
    }

    public fun getAllMunicipios(): Query<Municipio> = getAllMunicipios { id, clave, nombre,
                                                                         estadoId ->
        Municipio(
            id,
            clave,
            nombre,
            estadoId
        )
    }

    public fun <T : Any> getMunicipiosByEstado(estadoId: Long, mapper: (
        id: Long,
        clave: String,
        nombre: String,
        estadoId: Long,
    ) -> T): Query<T> = GetMunicipiosByEstadoQuery(estadoId) { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!,
            cursor.getLong(3)!!
        )
    }

    public fun getMunicipiosByEstado(estadoId: Long): Query<Municipio> =
        getMunicipiosByEstado(estadoId) { id, clave, nombre, estadoId_ ->
            Municipio(
                id,
                clave,
                nombre,
                estadoId_
            )
        }

    public fun <T : Any> getMunicipioById(id: Long, mapper: (
        id: Long,
        clave: String,
        nombre: String,
        estadoId: Long,
    ) -> T): Query<T> = GetMunicipioByIdQuery(id) { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!,
            cursor.getLong(3)!!
        )
    }

    public fun getMunicipioById(id: Long): Query<Municipio> = getMunicipioById(id) { id_, clave,
                                                                                     nombre, estadoId ->
        Municipio(
            id_,
            clave,
            nombre,
            estadoId
        )
    }

    public fun insertMunicipio(
        clave: String,
        nombre: String,
        estadoId: Long,
    ) {
        driver.execute(1_441_916_494,
            """INSERT OR IGNORE INTO Municipio(clave, nombre, estadoId) VALUES (?, ?, ?)""", 3) {
            bindString(0, clave)
            bindString(1, nombre)
            bindLong(2, estadoId)
        }
        notifyQueries(1_441_916_494) { emit ->
            emit("Municipio")
        }
    }

    private inner class GetMunicipiosByEstadoQuery<out T : Any>(
        public val estadoId: Long,
        mapper: (SqlCursor) -> T,
    ) : Query<T>(mapper) {
        override fun addListener(listener: Query.Listener) {
            driver.addListener("Municipio", listener = listener)
        }

        override fun removeListener(listener: Query.Listener) {
            driver.removeListener("Municipio", listener = listener)
        }

        override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
            driver.executeQuery(1_288_712_307,
                """SELECT m.id, m.clave, m.nombre, m.estadoId FROM Municipio m WHERE m.estadoId = ? ORDER BY m.nombre ASC""",
                mapper, 1) {
                bindLong(0, estadoId)
            }

        override fun toString(): String = "Municipio.sq:getMunicipiosByEstado"
    }

    private inner class GetMunicipioByIdQuery<out T : Any>(
        public val id: Long,
        mapper: (SqlCursor) -> T,
    ) : Query<T>(mapper) {
        override fun addListener(listener: Query.Listener) {
            driver.addListener("Municipio", listener = listener)
        }

        override fun removeListener(listener: Query.Listener) {
            driver.removeListener("Municipio", listener = listener)
        }

        override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
            driver.executeQuery(1_549_375_439,
                """SELECT Municipio.id, Municipio.clave, Municipio.nombre, Municipio.estadoId FROM Municipio WHERE id = ?""",
                mapper, 1) {
                bindLong(0, id)
            }

        override fun toString(): String = "Municipio.sq:getMunicipioById"
    }
}
