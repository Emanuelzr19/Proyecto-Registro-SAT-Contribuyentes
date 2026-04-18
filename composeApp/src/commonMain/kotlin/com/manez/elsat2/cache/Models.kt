package com.manez.elsat2.cache

data class Estado(
    val id: Long,
    val clave: String,
    val nombre: String
)

data class Municipio(
    val id: Long,
    val clave: String,
    val nombre: String,
    val estadoId: Long
)

enum class TipoPersona(val label: String) {
    FISICA("Persona Física"),
    MORAL("Persona Moral")
}

enum class RegimenFiscal(val clave: String, val descripcion: String) {
    RF_601("601", "General de Ley Personas Morales"),
    RF_603("603", "Personas Morales con Fines no Lucrativos"),
    RF_605("605", "Sueldos y Salarios e Ingresos Asimilados a Salarios"),
    RF_606("606", "Arrendamiento"),
    RF_607("607", "Régimen de Enajenación o Adquisición de Bienes"),
    RF_608("608", "Demás Ingresos"),
    RF_610("610", "Residentes en el Extranjero sin Establecimiento Permanente en México"),
    RF_611("611", "Ingresos por Dividendos (socios y accionistas)"),
    RF_612("612", "Personas Físicas con Actividades Empresariales y Profesionales"),
    RF_614("614", "Ingresos por intereses"),
    RF_615("615", "Régimen de los ingresos por obtención de premios"),
    RF_616("616", "Sin obligaciones fiscales"),
    RF_620("620", "Sociedades Cooperativas de Producción que optan por diferir sus ingresos"),
    RF_621("621", "Régimen de Incorporación Fiscal"),
    RF_622("622", "Actividades Agrícolas, Ganaderas, Silvícolas y Pesqueras"),
    RF_623("623", "Opcional para Grupos de Sociedades"),
    RF_624("624", "Coordinados"),
    RF_625("625", "Régimen de las Actividades Empresariales con ingresos a través de Plataformas Tecnológicas"),
    RF_626("626", "Régimen Simplificado de Confianza – RESICO")
}

enum class EstatusContribuyente(val label: String) {
    ACTIVO("Activo"),
    INACTIVO("Inactivo"),
    SUSPENDIDO("Suspendido")
}

data class Contribuyente(
    val id: Long = 0,
    val rfc: String,
    val tipoPersona: TipoPersona,

    val nombre: String? = null,
    val apellidoPaterno: String? = null,
    val apellidoMaterno: String? = null,

    val razonSocial: String? = null,

    val calle: String,
    val numeroExterior: String,
    val numeroInterior: String? = null,
    val colonia: String,
    val codigoPostal: String,
    val municipioId: Long,
    val estadoId: Long,

    val telefono: String? = null,
    val correoElectronico: String,

    val regimenFiscal: String,
    val actividadEconomica: String,
    val estatus: EstatusContribuyente = EstatusContribuyente.ACTIVO,
    val fechaAlta: String,

    val estadoNombre: String = "",
    val municipioNombre: String = ""
) {
    val nombreCompleto: String get() = when (tipoPersona) {
        TipoPersona.FISICA -> listOfNotNull(nombre, apellidoPaterno, apellidoMaterno).joinToString(" ")
        TipoPersona.MORAL -> razonSocial ?: ""
    }
}
