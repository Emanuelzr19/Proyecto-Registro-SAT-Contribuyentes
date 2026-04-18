package com.manez.elsat2.cache

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val dbPath = System.getProperty("user.home") + File.separator + ".sat_contribuyentes" + File.separator + "sat_contribuyentes.db"
        val dbDir = File(dbPath).parentFile
        if (!dbDir.exists()) dbDir.mkdirs()

        val driver = JdbcSqliteDriver("jdbc:sqlite:$dbPath")
        SATDatabase.Schema.create(driver)
        return driver
    }
}