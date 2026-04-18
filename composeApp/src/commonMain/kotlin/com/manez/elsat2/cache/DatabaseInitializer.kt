package com.manez.elsat2.cache

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


object DatabaseInitializer {

    suspend fun seed(db: SATDatabase) = withContext(Dispatchers.IO) {
        val count = db.estadoQueries.getAllEstados().executeAsList().size
        if (count > 0) return@withContext

        seedEstados(db)
        seedMunicipios(db)
    }

    private fun seedEstados(db: SATDatabase) {
        val estados = listOf(
            "AGU" to "Aguascalientes",
            "BCN" to "Baja California",
            "BCS" to "Baja California Sur",
            "CAM" to "Campeche",
            "CHP" to "Chiapas",
            "CHH" to "Chihuahua",
            "CMX" to "Ciudad de México",
            "COA" to "Coahuila",
            "COL" to "Colima",
            "DUR" to "Durango",
            "GUA" to "Guanajuato",
            "GRO" to "Guerrero",
            "HID" to "Hidalgo",
            "JAL" to "Jalisco",
            "MEX" to "Estado de México",
            "MIC" to "Michoacán",
            "MOR" to "Morelos",
            "NAY" to "Nayarit",
            "NLE" to "Nuevo León",
            "OAX" to "Oaxaca",
            "PUE" to "Puebla",
            "QUE" to "Querétaro",
            "ROO" to "Quintana Roo",
            "SLP" to "San Luis Potosí",
            "SIN" to "Sinaloa",
            "SON" to "Sonora",
            "TAB" to "Tabasco",
            "TAM" to "Tamaulipas",
            "TLA" to "Tlaxcala",
            "VER" to "Veracruz",
            "YUC" to "Yucatán",
            "ZAC" to "Zacatecas"
        )
        estados.forEach { (clave, nombre) ->
            db.estadoQueries.insertEstado(clave, nombre)
        }
    }

    private fun seedMunicipios(db: SATDatabase) {
        val estadoIds = db.estadoQueries.getAllEstados().executeAsList()
            .associate { it.clave to it.id }

        fun addMunicipios(clavEstado: String, municipios: List<Pair<String, String>>) {
            val eId = estadoIds[clavEstado] ?: return
            municipios.forEach { (clave, nombre) ->
                db.municipioQueries.insertMunicipio(clave, nombre, eId)
            }
        }

        addMunicipios("CMX", listOf(
            "002" to "Azcapotzalco", "003" to "Coyoacán", "004" to "Cuajimalpa de Morelos",
            "005" to "Gustavo A. Madero", "006" to "Iztacalco", "007" to "Iztapalapa",
            "008" to "La Magdalena Contreras", "009" to "Milpa Alta", "010" to "Álvaro Obregón",
            "011" to "Tláhuac", "012" to "Tlalpan", "013" to "Xochimilco",
            "014" to "Benito Juárez", "015" to "Cuauhtémoc", "016" to "Miguel Hidalgo",
            "017" to "Venustiano Carranza"
        ))
        addMunicipios("JAL", listOf(
            "039" to "Guadalajara", "040" to "El Salto", "051" to "Ixtlahuacán de los Membrillos",
            "070" to "Juanacatlán", "098" to "San Pedro Tlaquepaque", "101" to "Tlajomulco de Zúñiga",
            "102" to "Tlaquepaque", "120" to "Tonalá", "039" to "Guadalajara",
            "121" to "Zapopan", "122" to "Zapotlanejo"
        ))
        addMunicipios("NLE", listOf(
            "006" to "Apodaca", "019" to "Escobedo", "021" to "García",
            "026" to "General Mariano Escobedo", "030" to "Guadalupe", "039" to "Monterrey",
            "046" to "San Nicolás de los Garza", "047" to "San Pedro Garza García",
            "048" to "Santa Catarina", "049" to "Santiago", "051" to "Juárez"
        ))
        addMunicipios("MEX", listOf(
            "006" to "Atizapán de Zaragoza", "011" to "Chimalhuacán", "013" to "Coacalco de Berriozábal",
            "020" to "Cuautitlán", "024" to "Ecatepec de Morelos", "033" to "Ixtapaluca",
            "057" to "Naucalpan de Juárez", "058" to "Nezahualcóyotl", "066" to "Nicolás Romero",
            "075" to "Tecámac", "076" to "Texcoco", "104" to "Tlalnepantla de Baz",
            "108" to "Toluca", "109" to "Tultitlán", "122" to "Zinacantepec"
        ))
        addMunicipios("MIC", listOf(
            "003" to "Apatzingán", "013" to "Coalcomán de Vázquez Pallares",
            "022" to "Hidalgo", "028" to "La Piedad", "031" to "Lázaro Cárdenas",
            "053" to "Morelia", "060" to "Pátzcuaro", "064" to "Purépero",
            "079" to "Sahuayo", "096" to "Uruapan", "102" to "Zamora",
            "106" to "Zitácuaro", "045" to "Maravatío"
        ))
        addMunicipios("PUE", listOf(
            "004" to "Amozoc", "014" to "Atlixco", "034" to "Cuautlancingo",
            "048" to "Huejotzingo", "056" to "Juan C. Bonilla", "114" to "Puebla",
            "132" to "San Andrés Cholula", "136" to "San Martín Texmelucan",
            "140" to "San Pedro Cholula", "156" to "Tehuacán", "189" to "Tlatlauquitepec"
        ))
        addMunicipios("VER", listOf(
            "030" to "Coatzacoalcos", "039" to "Córdoba", "048" to "Papantla",
            "087" to "Martínez de la Torre", "193" to "Orizaba", "212" to "Poza Rica de Hidalgo",
            "231" to "San Andrés Tuxtla", "193" to "Orizaba", "212" to "Poza Rica de Hidalgo",
            "231" to "Tuxpan", "297" to "Veracruz", "298" to "Xalapa", "203" to "Perote"
        ))
        addMunicipios("GUA", listOf(
            "015" to "Celaya", "020" to "Coroneo", "024" to "Guanajuato",
            "028" to "Irapuato", "031" to "León", "034" to "Moroleón",
            "035" to "Ocampo", "039" to "Pénjamo", "046" to "Salamanca",
            "048" to "San Felipe", "053" to "San Francisco del Rincón",
            "067" to "Silao de la Victoria"
        ))
        addMunicipios("TAM", listOf(
            "004" to "Altamira", "007" to "Brownsville (frontera)", "010" to "Ciudad Madero",
            "013" to "Mante", "021" to "Matamoros", "022" to "Méndez",
            "028" to "Nuevo Laredo", "034" to "Reynosa", "036" to "San Fernando",
            "038" to "Tampico", "039" to "Tula", "041" to "Victoria"
        ))
        addMunicipios("SON", listOf(
            "018" to "Caborca", "029" to "Guaymas", "030" to "Hermosillo",
            "031" to "Huatabampo", "036" to "Magdalena", "051" to "Navojoa",
            "057" to "Nogales", "068" to "San Luis Río Colorado", "069" to "Santa Ana",
            "072" to "Agua Prieta"
        ))
        addMunicipios("AGU", listOf("001" to "Aguascalientes", "002" to "Asientos", "003" to "Calvillo", "011" to "Jesús María"))
        addMunicipios("BCN", listOf("001" to "Ensenada", "002" to "Mexicali", "003" to "Tecate", "004" to "Tijuana", "005" to "Playas de Rosarito"))
        addMunicipios("BCS", listOf("001" to "Comondú", "002" to "Mulegé", "003" to "La Paz", "008" to "Los Cabos", "009" to "Loreto"))
        addMunicipios("CAM", listOf("001" to "Calkiní", "002" to "Campeche", "003" to "Carmen", "009" to "Escárcega"))
        addMunicipios("CHP", listOf("001" to "Acacoyagua", "028" to "Comitán de Domínguez", "078" to "San Cristóbal de las Casas", "101" to "Tapachula", "106" to "Tuxtla Gutiérrez"))
        addMunicipios("CHH", listOf("006" to "Chihuahua", "019" to "Delicias", "032" to "Cuauhtémoc", "037" to "Hidalgo del Parral", "052" to "Juárez"))
        addMunicipios("COA", listOf("002" to "Acuña", "007" to "Monclova", "021" to "Piedras Negras", "027" to "Saltillo", "030" to "Torreón"))
        addMunicipios("COL", listOf("001" to "Armería", "002" to "Colima", "003" to "Comala", "004" to "Coquimatlán", "010" to "Manzanillo"))
        addMunicipios("DUR", listOf("001" to "Canatlán", "002" to "Canelas", "005" to "Durango", "027" to "Gómez Palacio"))
        addMunicipios("GRO", listOf("001" to "Acapulco", "030" to "Chilpancingo", "035" to "Iguala", "065" to "Taxco de Alarcón", "076" to "Zihuatanejo"))
        addMunicipios("HID", listOf("013" to "Mineral del Monte", "048" to "Pachuca de Soto", "051" to "Tizayuca", "052" to "Tula de Allende"))
        addMunicipios("MOR", listOf("001" to "Cuernavaca", "007" to "Cuautla", "010" to "Jiutepec", "011" to "Jojutla", "025" to "Temixco"))
        addMunicipios("NAY", listOf("001" to "Acaponeta", "003" to "Compostela", "011" to "Santiago Ixcuintla", "013" to "Tepic"))
        addMunicipios("OAX", listOf("067" to "Oaxaca de Juárez", "392" to "Salina Cruz", "386" to "San Juan Bautista Tuxtepec", "295" to "Miahuatlán de Porfirio Díaz"))
        addMunicipios("QUE", listOf("001" to "Amealco de Bonfil", "006" to "El Marqués", "014" to "Querétaro", "015" to "San Juan del Río"))
        addMunicipios("ROO", listOf("001" to "Cozumel", "002" to "Felipe Carrillo Puerto", "003" to "Isla Mujeres", "004" to "Othón P. Blanco", "005" to "Benito Juárez"))
        addMunicipios("SLP", listOf("003" to "Cd. Valles", "028" to "San Luis Potosí", "035" to "Soledad de Graciano Sánchez"))
        addMunicipios("SIN", listOf("002" to "Ahome", "005" to "Culiacán", "006" to "Choix", "011" to "Mazatlán", "015" to "Navolato"))
        addMunicipios("TAB", listOf("001" to "Balancán", "002" to "Cárdenas", "004" to "Comalcalco", "017" to "Villahermosa"))
        addMunicipios("TLA", listOf("001" to "Amaxac de Guerrero", "033" to "Tlaxcala", "029" to "San Pablo del Monte"))
        addMunicipios("YUC", listOf("001" to "Abalá", "041" to "Mérida", "050" to "Motul", "058" to "Tekax", "106" to "Umán"))
        addMunicipios("ZAC", listOf("001" to "Apozol", "010" to "Concepción del Oro", "017" to "Fresnillo", "028" to "Guadalupe", "056" to "Zacatecas"))
    }
}