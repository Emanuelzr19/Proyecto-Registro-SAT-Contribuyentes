package com.manez.elsat2.cache.functions

import kotlin.Long
import kotlin.String

public data class SearchContribuyentes(
    public val id: Long,
    public val rfc: String,
    public val tipoPersona: String,
    public val nombre: String?,
    public val apellidoPaterno: String?,
    public val apellidoMaterno: String?,
    public val razonSocial: String?,
    public val calle: String,
    public val numeroExterior: String,
    public val numeroInterior: String?,
    public val colonia: String,
    public val codigoPostal: String,
    public val municipioId: Long,
    public val estadoId: Long,
    public val telefono: String?,
    public val correoElectronico: String,
    public val regimenFiscal: String,
    public val actividadEconomica: String,
    public val estatus: String,
    public val fechaAlta: String,
    public val estadoNombre: String,
    public val municipioNombre: String,
)
