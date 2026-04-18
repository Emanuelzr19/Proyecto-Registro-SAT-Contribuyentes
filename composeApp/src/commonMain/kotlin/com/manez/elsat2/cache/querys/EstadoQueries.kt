package com.manez.elsat2.cache.querys

import app.cash.sqldelight.Query
import app.cash.sqldelight.TransacterImpl
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlCursor
import app.cash.sqldelight.db.SqlDriver
import com.manez.elsat2.cache.Estado

public class EstadoQueries(
    driver: SqlDriver,
) : TransacterImpl(driver) {
    public fun <T : Any> getAllEstados(mapper: (
        id: Long,
        clave: String,
        nombre: String,
    ) -> T): Query<T> = Query(-655_887_719, arrayOf("Estado"), driver, "Estado.sq", "getAllEstados",
        "SELECT Estado.id, Estado.clave, Estado.nombre FROM Estado ORDER BY nombre ASC") { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!
        )
    }

    public fun getAllEstados(): Query<Estado> = getAllEstados { id, clave, nombre ->
        Estado(
            id,
            clave,
            nombre
        )
    }

    public fun <T : Any> getEstadoById(id: Long, mapper: (
        id: Long,
        clave: String,
        nombre: String,
    ) -> T): Query<T> = GetEstadoByIdQuery(id) { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!
        )
    }

    public fun getEstadoById(id: Long): Query<Estado> = getEstadoById(id) { id_, clave, nombre ->
        Estado(
            id_,
            clave,
            nombre
        )
    }

    public fun <T : Any> getEstadoByClave(clave: String, mapper: (
        id: Long,
        clave: String,
        nombre: String,
    ) -> T): Query<T> = GetEstadoByClaveQuery(clave) { cursor ->
        mapper(
            cursor.getLong(0)!!,
            cursor.getString(1)!!,
            cursor.getString(2)!!
        )
    }

    public fun getEstadoByClave(clave: String): Query<Estado> = getEstadoByClave(clave) { id, clave_,
                                                                                          nombre ->
        Estado(
            id,
            clave_,
            nombre
        )
    }

    public fun insertEstado(clave: String, nombre: String) {
        driver.execute(-904_210_712, """INSERT OR IGNORE INTO Estado(clave, nombre) VALUES (?, ?)""", 2)
        {
            bindString(0, clave)
            bindString(1, nombre)
        }
        notifyQueries(-904_210_712) { emit ->
            emit("Estado")
        }
    }

    private inner class GetEstadoByIdQuery<out T : Any>(
        public val id: Long,
        mapper: (SqlCursor) -> T,
    ) : Query<T>(mapper) {
        override fun addListener(listener: Listener) {
            driver.addListener("Estado", listener = listener)
        }

        override fun removeListener(listener: Listener) {
            driver.removeListener("Estado", listener = listener)
        }

        override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
            driver.executeQuery(-1_506_300_411,
                """SELECT Estado.id, Estado.clave, Estado.nombre FROM Estado WHERE id = ?""", mapper, 1) {
                bindLong(0, id)
            }

        override fun toString(): String = "Estado.sq:getEstadoById"
    }

    private inner class GetEstadoByClaveQuery<out T : Any>(
        public val clave: String,
        mapper: (SqlCursor) -> T,
    ) : Query<T>(mapper) {
        override fun addListener(listener: Listener) {
            driver.addListener("Estado", listener = listener)
        }

        override fun removeListener(listener: Listener) {
            driver.removeListener("Estado", listener = listener)
        }

        override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
            driver.executeQuery(-382_441_315,
                """SELECT Estado.id, Estado.clave, Estado.nombre FROM Estado WHERE clave = ?""", mapper, 1)
            {
                bindString(0, clave)
            }

        override fun toString(): String = "Estado.sq:getEstadoByClave"
    }
}
