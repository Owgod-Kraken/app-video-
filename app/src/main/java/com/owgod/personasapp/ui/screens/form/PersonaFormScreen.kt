package com.owgod.personasapp.ui.screens.form

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MarkunreadMailbox
import androidx.compose.material.icons.filled.Signpost
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.owgod.personasapp.viewmodel.PersonaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonaFormScreen(
    viewModel: PersonaViewModel,
    personaId: Long?,
    onNavigateBack: () -> Unit
) {
    val formState by viewModel.formState.collectAsState()
    val isEditing = personaId != null && personaId > 0

    LaunchedEffect(personaId) {
        if (isEditing) {
            viewModel.loadPersona(personaId!!)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (isEditing) "Editar Persona" else "Nueva Persona")
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(
                value = formState.nombre,
                onValueChange = { viewModel.updateFormField("nombre", it) },
                label = { Text("Nombre completo") },
                leadingIcon = {
                    Icon(Icons.Default.Badge, contentDescription = null)
                },
                isError = formState.nombreError,
                supportingText = {
                    if (formState.nombreError) Text("El nombre es obligatorio")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = formState.direccion,
                onValueChange = { viewModel.updateFormField("direccion", it) },
                label = { Text("Direccion") },
                leadingIcon = {
                    Icon(Icons.Default.Home, contentDescription = null)
                },
                isError = formState.direccionError,
                supportingText = {
                    if (formState.direccionError) Text("La direccion es obligatoria")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = formState.calle,
                onValueChange = { viewModel.updateFormField("calle", it) },
                label = { Text("Calle") },
                leadingIcon = {
                    Icon(Icons.Default.Signpost, contentDescription = null)
                },
                isError = formState.calleError,
                supportingText = {
                    if (formState.calleError) Text("La calle es obligatoria")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = formState.codigoPostal,
                onValueChange = { viewModel.updateFormField("codigoPostal", it) },
                label = { Text("Codigo Postal") },
                leadingIcon = {
                    Icon(Icons.Default.MarkunreadMailbox, contentDescription = null)
                },
                isError = formState.codigoPostalError,
                supportingText = {
                    if (formState.codigoPostalError) Text("El codigo postal es obligatorio")
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = formState.ciudad,
                onValueChange = { viewModel.updateFormField("ciudad", it) },
                label = { Text("Ciudad") },
                leadingIcon = {
                    Icon(Icons.Default.LocationCity, contentDescription = null)
                },
                isError = formState.ciudadError,
                supportingText = {
                    if (formState.ciudadError) Text("La ciudad es obligatoria")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = formState.estado,
                onValueChange = { viewModel.updateFormField("estado", it) },
                label = { Text("Estado") },
                leadingIcon = {
                    Icon(Icons.Default.Map, contentDescription = null)
                },
                isError = formState.estadoError,
                supportingText = {
                    if (formState.estadoError) Text("El estado es obligatorio")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    viewModel.validateAndSave(personaId) {
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isEditing) "Actualizar Persona" else "Guardar Persona",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
