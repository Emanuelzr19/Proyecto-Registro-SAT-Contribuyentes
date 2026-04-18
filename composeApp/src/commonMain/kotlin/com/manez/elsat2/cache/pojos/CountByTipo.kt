package com.manez.elsat2.cache.pojos

import kotlin.Long
import kotlin.String

public data class CountByTipo(
    public val tipoPersona: String,
    public val total: Long,
)