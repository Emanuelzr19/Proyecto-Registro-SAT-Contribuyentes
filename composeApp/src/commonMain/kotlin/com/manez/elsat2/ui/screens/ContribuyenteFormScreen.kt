package com.manez.elsat2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.manez.elsat2.cache.TipoPersona
import com.manez.elsat2.cache.di.rememberKoinViewModel
import com.manez.elsat2.ui.components.SatDropdown
import com.manez.elsat2.ui.components.SatTextField
import com.manez.elsat2.ui.components.SectionTitle
import com.manez.elsat2.viewmodel.ContribuyenteFormViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContribuyenteFormScreen(
    contribuyenteId: Long = 0L,
    onNavigateBack: () -> Unit,
    onSaveSuccess: () -> Unit,
    viewModel: ContribuyenteFormViewModel = rememberKoinViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(contribuyenteId) {
        if (contribuyenteId != 0L) viewModel.loadContribuyente(contribuyenteId)
    }
    LaunchedEffect(state.saveSuccess) {
        if (state.saveSuccess) { viewModel.clearSaveSuccess(); onSaveSuccess() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (state.isEditMode) "Modificar Contribuyente" else "Nuevo Contribuyente") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Regresar")
                    }
                },
                actions = {
                    if (state.isSaving) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp).padding(end = 16.dp), strokeWidth = 2.dp)
                    } else {
                        IconButton(onClick = viewModel::save) {
                            Icon(Icons.Default.Check, "Guardar")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Spacer(Modifier.height(8.dp))


            SectionTitle("Datos Generales")

            SatTextField(
                state.rfc, viewModel::onRfcChange, "RFC *",
                isError = state.rfcError != null, errorMessage = state.rfcError,
                placeholder = "XAXX010101000"
            )

            SatDropdown(
                items = TipoPersona.entries,
                selectedItem = state.tipoPersona,
                onItemSelected = viewModel::onTipoPersonaChange,
                label = "Tipo de Persona *",
                itemLabel = { it.label }
            )

            if (state.tipoPersona == TipoPersona.FISICA) {
                SatTextField(
                    state.nombre, viewModel::onNombreChange, "Nombre(s) *",
                    isError = state.nombreError != null, errorMessage = state.nombreError
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SatTextField(
                        state.apellidoPaterno, viewModel::onApellidoPaternoChange,
                        "Apellido Paterno *", modifier = Modifier.weight(1f)
                    )
                    SatTextField(
                        state.apellidoMaterno, viewModel::onApellidoMaternoChange,
                        "Apellido Materno", modifier = Modifier.weight(1f)
                    )
                }
            } else {
                SatTextField(
                    state.razonSocial, viewModel::onRazonSocialChange, "Razón Social *",
                    isError = state.nombreError != null, errorMessage = state.nombreError
                )
            }

            SectionTitle("Domicilio Fiscal")

            SatTextField(state.calle, viewModel::onCalleChange, "Calle *")

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SatTextField(
                    state.numeroExterior, viewModel::onNumeroExteriorChange,
                    "No. Ext. *", modifier = Modifier.weight(1f)
                )
                SatTextField(
                    state.numeroInterior, viewModel::onNumeroInteriorChange,
                    "No. Int.", modifier = Modifier.weight(1f)
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SatTextField(
                    state.colonia, viewModel::onColoniaChange,
                    "Colonia *", modifier = Modifier.weight(1f)
                )
                SatTextField(
                    state.codigoPostal, viewModel::onCodigoPostalChange,
                    "C.P. *", modifier = Modifier.weight(0.5f)
                )
            }

            SatDropdown(
                items = state.estados,
                selectedItem = state.selectedEstado,
                onItemSelected = viewModel::onEstadoSelected,
                label = "Estado *",
                itemLabel = { it.nombre }
            )

            SatDropdown(
                items = state.municipios,
                selectedItem = state.selectedMunicipio,
                onItemSelected = viewModel::onMunicipioSelected,
                label = "Municipio *  ${if (state.selectedEstado == null) "(seleccione un estado primero)" else ""}",
                itemLabel = { it.nombre },
                enabled = state.selectedEstado != null
            )


            SectionTitle("Datos de Contacto")

            SatTextField(
                state.correoElectronico, viewModel::onCorreoChange,
                "Correo Electrónico *",
                isError = state.correoError != null, errorMessage = state.correoError
            )
            SatTextField(state.telefono, viewModel::onTelefonoChange, "Teléfono")


            SectionTitle("Información Fiscal")

            SatDropdown(
                items = state.regimenesFiscales,
                selectedItem = state.selectedRegimenFiscal,
                onItemSelected = viewModel::onRegimenFiscalSelected,
                label = "Régimen Fiscal *",
                itemLabel = { "${it.clave} - ${it.descripcion}" }
            )

            SatTextField(
                state.actividadEconomica, viewModel::onActividadChange,
                "Actividad Económica *"
            )

            SatDropdown(
                items = state.estatuses,
                selectedItem = state.estatus,
                onItemSelected = viewModel::onEstatusChange,
                label = "Estatus",
                itemLabel = { it.label }
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = viewModel::save,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                enabled = !state.isSaving
            ) {
                if (state.isSaving) {
                    CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Icon(Icons.Default.Check, null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (state.isEditMode) "Actualizar Contribuyente" else "Registrar Contribuyente")
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    state.errorMessage?.let { msg ->
        AlertDialog(
            onDismissRequest = viewModel::clearError,
            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(40.dp)
                )
            },
            title = {
                Text(
                    text = "¡Datos incompletos!",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.error
                )
            },
            text = {
                Text(
                    text = msg,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            confirmButton = {
                Button(
                    onClick = viewModel::clearError,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Aceptar", color = MaterialTheme.colorScheme.onError)
                }
            },
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    }
}
