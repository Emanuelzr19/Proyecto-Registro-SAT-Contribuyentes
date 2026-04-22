package com.manez.elsat2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.manez.elsat2.cache.Contribuyente
import com.manez.elsat2.cache.Estado
import com.manez.elsat2.cache.EstatusContribuyente
import com.manez.elsat2.cache.Municipio
import com.manez.elsat2.cache.RegimenFiscal
import com.manez.elsat2.cache.TipoPersona
import com.manez.elsat2.cache.repository.ContribuyenteRepository
import com.manez.elsat2.cache.repository.EstadoRepository
import com.manez.elsat2.cache.repository.MunicipioRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime


data class FormUiState(
    val estados: List<Estado> = emptyList(),
    val municipios: List<Municipio> = emptyList(),
    val regimenesFiscales: List<RegimenFiscal> = RegimenFiscal.entries,
    val estatuses: List<EstatusContribuyente> = EstatusContribuyente.entries,

    val id: Long = 0,
    val rfc: String = "",
    val tipoPersona: TipoPersona = TipoPersona.FISICA,
    val nombre: String = "",
    val apellidoPaterno: String = "",
    val apellidoMaterno: String = "",
    val razonSocial: String = "",
    val calle: String = "",
    val numeroExterior: String = "",
    val numeroInterior: String = "",
    val colonia: String = "",
    val codigoPostal: String = "",
    val selectedEstado: Estado? = null,
    val selectedMunicipio: Municipio? = null,
    val telefono: String = "",
    val correoElectronico: String = "",
    val selectedRegimenFiscal: RegimenFiscal? = null,
    val actividadEconomica: String = "",
    val estatus: EstatusContribuyente = EstatusContribuyente.ACTIVO,
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val errorMessage: String? = null,
    val isEditMode: Boolean = false,
    val rfcError: String? = null,
    val nombreError: String? = null,
    val correoError: String? = null,
)

@OptIn(ExperimentalCoroutinesApi::class)
class ContribuyenteFormViewModel(
    private val contribuyenteRepo: ContribuyenteRepository,
    private val estadoRepo: EstadoRepository,
    private val municipioRepo: MunicipioRepository
) : ViewModel() {

    private val _state = MutableStateFlow(FormUiState())
    val state: StateFlow<FormUiState> = _state.asStateFlow()

    private val selectedEstadoId = MutableStateFlow<Long?>(null)

    init {
        viewModelScope.launch {
            estadoRepo.getAllEstados().collect { estados ->
                _state.update { it.copy(estados = estados) }
            }
        }
        viewModelScope.launch {
            selectedEstadoId.flatMapLatest { estadoId ->
                if (estadoId != null) municipioRepo.getMunicipiosByEstado(estadoId)
                else flowOf(emptyList())
            }.collect { municipios ->
                _state.update { it.copy(municipios = municipios, selectedMunicipio = null) }
            }
        }
    }

    fun loadContribuyente(id: Long) {
        if (id == 0L) return
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            val c = contribuyenteRepo.getContribuyenteById(id) ?: return@launch
            val regimen = RegimenFiscal.entries.find { it.clave == c.regimenFiscal }


            selectedEstadoId.value = c.estadoId
            val municipios = municipioRepo.getMunicipiosByEstado(c.estadoId)
                .first()

            _state.update { s ->
                s.copy(
                    id = c.id,
                    rfc = c.rfc,
                    tipoPersona = c.tipoPersona,
                    nombre = c.nombre ?: "",
                    apellidoPaterno = c.apellidoPaterno ?: "",
                    apellidoMaterno = c.apellidoMaterno ?: "",
                    razonSocial = c.razonSocial ?: "",
                    calle = c.calle,
                    numeroExterior = c.numeroExterior,
                    numeroInterior = c.numeroInterior ?: "",
                    colonia = c.colonia,
                    codigoPostal = c.codigoPostal,
                    selectedEstado = s.estados.find { it.id == c.estadoId },
                    municipios = municipios,
                    selectedMunicipio = municipios.find { it.id == c.municipioId },
                    telefono = c.telefono ?: "",
                    correoElectronico = c.correoElectronico,
                    selectedRegimenFiscal = regimen,
                    actividadEconomica = c.actividadEconomica,
                    estatus = c.estatus,
                    isLoading = false,
                    isEditMode = true
                )
            }
        }
    }

    fun onRfcChange(v: String) = _state.update { it.copy(rfc = v.uppercase(), rfcError = null) }
    fun onTipoPersonaChange(v: TipoPersona) = _state.update { it.copy(tipoPersona = v) }
    fun onNombreChange(v: String) = _state.update { it.copy(nombre = v, nombreError = null) }
    fun onApellidoPaternoChange(v: String) = _state.update { it.copy(apellidoPaterno = v) }
    fun onApellidoMaternoChange(v: String) = _state.update { it.copy(apellidoMaterno = v) }
    fun onRazonSocialChange(v: String) = _state.update { it.copy(razonSocial = v, nombreError = null) }
    fun onCalleChange(v: String) = _state.update { it.copy(calle = v) }
    fun onNumeroExteriorChange(v: String) = _state.update { it.copy(numeroExterior = v) }
    fun onNumeroInteriorChange(v: String) = _state.update { it.copy(numeroInterior = v) }
    fun onColoniaChange(v: String) = _state.update { it.copy(colonia = v) }
    fun onCodigoPostalChange(v: String) = _state.update { it.copy(codigoPostal = v) }
    fun onTelefonoChange(v: String) = _state.update { it.copy(telefono = v) }
    fun onCorreoChange(v: String) = _state.update { it.copy(correoElectronico = v, correoError = null) }
    fun onActividadChange(v: String) = _state.update { it.copy(actividadEconomica = v) }
    fun onEstatusChange(v: EstatusContribuyente) = _state.update { it.copy(estatus = v) }

    fun onEstadoSelected(estado: Estado) {
        _state.update { it.copy(selectedEstado = estado, selectedMunicipio = null) }
        selectedEstadoId.value = estado.id
    }

    fun onMunicipioSelected(municipio: Municipio) {
        _state.update { it.copy(selectedMunicipio = municipio) }
    }

    fun onRegimenFiscalSelected(regimen: RegimenFiscal) {
        _state.update { it.copy(selectedRegimenFiscal = regimen) }
    }

    fun save() {
        val s = _state.value
        if (!validate(s)) return

        viewModelScope.launch {
            _state.update { it.copy(isSaving = true) }
            try {
                val fechaAlta = if (s.isEditMode) {
                    contribuyenteRepo.getContribuyenteById(s.id)?.fechaAlta ?: currentDate()
                } else currentDate()

                val contribuyente = Contribuyente(
                    id = s.id,
                    rfc = s.rfc,
                    tipoPersona = s.tipoPersona,
                    nombre = s.nombre.takeIf { s.tipoPersona == TipoPersona.FISICA && it.isNotBlank() },
                    apellidoPaterno = s.apellidoPaterno.takeIf { it.isNotBlank() },
                    apellidoMaterno = s.apellidoMaterno.takeIf { it.isNotBlank() },
                    razonSocial = s.razonSocial.takeIf { s.tipoPersona == TipoPersona.MORAL && it.isNotBlank() },
                    calle = s.calle,
                    numeroExterior = s.numeroExterior,
                    numeroInterior = s.numeroInterior.takeIf { it.isNotBlank() },
                    colonia = s.colonia,
                    codigoPostal = s.codigoPostal,
                    municipioId = s.selectedMunicipio!!.id,
                    estadoId = s.selectedEstado!!.id,
                    telefono = s.telefono.takeIf { it.isNotBlank() },
                    correoElectronico = s.correoElectronico,
                    regimenFiscal = s.selectedRegimenFiscal!!.clave,
                    actividadEconomica = s.actividadEconomica,
                    estatus = s.estatus,
                    fechaAlta = fechaAlta
                )

            runCatching {
                if (s.isEditMode) contribuyenteRepo.updateContribuyente(contribuyente)
                else contribuyenteRepo.insertContribuyente(contribuyente)
            }.onSuccess {
                _state.update { it.copy(isSaving = false, saveSuccess = true) }
            }.onFailure { e ->
                _state.update { it.copy(isSaving = false, errorMessage = "Error al guardar: ${e.message}") }
            }
            } catch (e: NullPointerException) {
                _state.update { it.copy(isSaving = false, errorMessage = "Verifica bien los datos") }

            }catch (e: Exception) {
                _state.update { it.copy(isSaving = false, errorMessage = "Verifica bien los datos") }
            }
        }
    }

    private fun validate(s: FormUiState): Boolean {
        var valid = true
        if (s.rfc.length !in 12..13) {
            _state.update { it.copy(rfcError = "RFC inválido (12-13 caracteres)") }
            valid = false
        }
        if (s.tipoPersona == TipoPersona.FISICA && s.nombre.isBlank()) {
            _state.update { it.copy(nombreError = "El nombre es requerido") }
            valid = false
        }
        if (s.tipoPersona == TipoPersona.MORAL && s.razonSocial.isBlank()) {
            _state.update { it.copy(nombreError = "La razón social es requerida") }
            valid = false
        }
        if (!s.correoElectronico.contains("@")) {
            _state.update { it.copy(correoError = "Correo inválido") }
            valid = false
        }
        if (s.selectedEstado == null || s.selectedMunicipio == null) {
            _state.update { it.copy(errorMessage = "Verifica bien los datos") }
            valid = false
        }
        return valid
    }

    fun clearError() = _state.update { it.copy(errorMessage = null) }
    fun clearSaveSuccess() = _state.update { it.copy(saveSuccess = false) }



    private fun currentDate(): String {
        val now = kotlin.time.Instant.fromEpochMilliseconds(System.currentTimeMillis())
            .toLocalDateTime(TimeZone.currentSystemDefault())

        return now.date.toString()
    }

}
