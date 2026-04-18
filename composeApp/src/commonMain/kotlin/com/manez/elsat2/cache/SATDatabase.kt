package com.manez.elsat2.cache

import app.cash.sqldelight.Transacter
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.db.SqlSchema
import com.manez.elsat2.cache.querys.ContribuyenteQueries
import com.manez.elsat2.cache.querys.EstadoQueries
import com.manez.elsat2.cache.querys.MunicipioQueries

public interface SATDatabase : Transacter {
    public val contribuyenteQueries: ContribuyenteQueries

    public val estadoQueries: EstadoQueries

    public val municipioQueries: MunicipioQueries

    public companion object {
        public val Schema: SqlSchema<QueryResult.Value<Unit>>
            get() = SATDatabase::class.schema

        public operator fun invoke(driver: SqlDriver): SATDatabase =
            SATDatabase::class.newInstance(driver)
    }
}