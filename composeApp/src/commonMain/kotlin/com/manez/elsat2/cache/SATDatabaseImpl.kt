package com.manez.elsat2.cache

import app.cash.sqldelight.TransacterImpl
import app.cash.sqldelight.db.AfterVersion
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.db.SqlSchema
import com.manez.elsat2.cache.querys.ContribuyenteQueries
import com.manez.elsat2.cache.querys.EstadoQueries
import com.manez.elsat2.cache.querys.MunicipioQueries
import kotlin.reflect.KClass

internal val KClass<SATDatabase>.schema: SqlSchema<QueryResult.Value<Unit>>
    get() = SATDatabaseImpl.Schema

internal fun KClass<SATDatabase>.newInstance(driver: SqlDriver): SATDatabase =
    SATDatabaseImpl(driver)

private class SATDatabaseImpl(
    driver: SqlDriver,
) : TransacterImpl(driver), SATDatabase {
    override val contribuyenteQueries: ContribuyenteQueries = ContribuyenteQueries(driver)

    override val estadoQueries: EstadoQueries = EstadoQueries(driver)

    override val municipioQueries: MunicipioQueries = MunicipioQueries(driver)

    public object Schema : SqlSchema<QueryResult.Value<Unit>> {
        override val version: Long
            get() = 1

        override fun create(driver: SqlDriver): QueryResult.Value<Unit> {
            driver.execute(null, """
          |CREATE TABLE IF NOT EXISTS Contribuyente (
          |    id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
          |    rfc TEXT NOT NULL UNIQUE,
          |    tipoPersona TEXT NOT NULL, -- 'FISICA' | 'MORAL'
          |    -- Persona Física
          |    nombre TEXT,
          |    apellidoPaterno TEXT,
          |    apellidoMaterno TEXT,
          |    -- Persona Moral
          |    razonSocial TEXT,
          |    -- Domicilio Fiscal
          |    calle TEXT NOT NULL,
          |    numeroExterior TEXT NOT NULL,
          |    numeroInterior TEXT,
          |    colonia TEXT NOT NULL,
          |    codigoPostal TEXT NOT NULL,
          |    municipioId INTEGER NOT NULL,
          |    estadoId INTEGER NOT NULL,
          |    -- Contacto
          |    telefono TEXT,
          |    correoElectronico TEXT NOT NULL,
          |    -- Régimen Fiscal
          |    regimenFiscal TEXT NOT NULL,
          |    -- Actividad Económica
          |    actividadEconomica TEXT NOT NULL,
          |    -- Estado del contribuyente
          |    estatus TEXT NOT NULL DEFAULT 'ACTIVO', -- 'ACTIVO' | 'INACTIVO' | 'SUSPENDIDO'
          |    fechaAlta TEXT NOT NULL,
          |    FOREIGN KEY (municipioId) REFERENCES Municipio(id),
          |    FOREIGN KEY (estadoId) REFERENCES Estado(id)
          |)
          """.trimMargin(), 0)
            driver.execute(null, """
          |CREATE TABLE IF NOT EXISTS Estado (
          |    id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
          |    clave TEXT NOT NULL UNIQUE,
          |    nombre TEXT NOT NULL
          |)
          """.trimMargin(), 0)
            driver.execute(null, """
          |CREATE TABLE IF NOT EXISTS Municipio (
          |    id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
          |    clave TEXT NOT NULL,
          |    nombre TEXT NOT NULL,
          |    estadoId INTEGER NOT NULL,
          |    FOREIGN KEY (estadoId) REFERENCES Estado(id)
          |)
          """.trimMargin(), 0)
            return QueryResult.Unit
        }

        override fun migrate(
            driver: SqlDriver,
            oldVersion: Long,
            newVersion: Long,
            vararg callbacks: AfterVersion,
        ): QueryResult.Value<Unit> = QueryResult.Unit
    }
}
