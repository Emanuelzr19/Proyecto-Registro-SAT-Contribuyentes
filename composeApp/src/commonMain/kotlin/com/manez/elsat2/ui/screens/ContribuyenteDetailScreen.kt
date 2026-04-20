package com.manez.elsat2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.manez.elsat2.cache.RegimenFiscal
import com.manez.elsat2.cache.TipoPersona
import com.manez.elsat2.cache.di.rememberKoinViewModel
import com.manez.elsat2.ui.components.DetailRow
import com.manez.elsat2.ui.components.SectionTitle
import com.manez.elsat2.viewmodel.ContribuyenteDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContribuyenteDetailScreen(
    contribuyenteId: Long,
    onNavigateBack: () -> Unit,
    onNavigateToEdit: () -> Unit,
    onDeleteSuccess: () -> Unit,
    viewModel: ContribuyenteDetailViewModel = rememberKoinViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(contribuyenteId) { viewModel.load(contribuyenteId) }
    LaunchedEffect(state.deleteSuccess) { if (state.deleteSuccess) onDeleteSuccess() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Contribuyente") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Regresar")
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToEdit) { Icon(Icons.Default.Edit, "Editar") }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, "Eliminar",
                            tint = MaterialTheme.colorScheme.errorContainer)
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

        val c = state.contribuyente ?: run {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Contribuyente no encontrado")
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(56.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (c.tipoPersona == TipoPersona.FISICA)
                                    Icons.Default.Person else Icons.Default.AccountBox,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(c.nombreCompleto,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold)
                        Text(c.rfc,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold)
                        Text(c.tipoPersona.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    SectionTitle("Domicilio Fiscal")
                    val domicilio = buildString {
                        append(c.calle).append(" ").append(c.numeroExterior)
                        if (!c.numeroInterior.isNullOrBlank()) append(" Int. ${c.numeroInterior}")
                        append(", Col. ").append(c.colonia)
                        append(", C.P. ").append(c.codigoPostal)
                    }
                    DetailRow("Domicilio", domicilio)
                    DetailRow("Municipio", c.municipioNombre)
                    DetailRow("Estado", c.estadoNombre)

                    Spacer(Modifier.height(8.dp))
                    SectionTitle("Contacto")
                    DetailRow("Correo", c.correoElectronico)
                    DetailRow("Teléfono", c.telefono ?: "")

                    Spacer(Modifier.height(8.dp))
                    SectionTitle("Información Fiscal")
                    val regimen = RegimenFiscal.entries.find { it.clave == c.regimenFiscal }
                    DetailRow("Régimen Fiscal",
                        if (regimen != null) "${regimen.clave} - ${regimen.descripcion}"
                        else c.regimenFiscal)
                    DetailRow("Actividad Económica", c.actividadEconomica)
                    DetailRow("Estatus", c.estatus.label)
                    DetailRow("Fecha de Alta", c.fechaAlta)
                }
            }

            Spacer(Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onNavigateToEdit, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Edit, null)
                    Spacer(Modifier.width(4.dp))
                    Text("Editar")
                }
                Button(
                    onClick = { showDeleteDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Delete, null)
                    Spacer(Modifier.width(4.dp))
                    Text("Eliminar")
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            icon = { Icon(Icons.Default.Warning, null, tint = MaterialTheme.colorScheme.error) },
            title = { Text("Eliminar contribuyente") },
            text = { Text("¿Confirma la eliminación de este contribuyente? Esta acción es permanente.") },
            confirmButton = {
                TextButton(onClick = { viewModel.delete(contribuyenteId); showDeleteDialog = false }) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancelar") }
            }
        )
    }
}
