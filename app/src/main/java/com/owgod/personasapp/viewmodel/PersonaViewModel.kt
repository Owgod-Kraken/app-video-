package com.owgod.personasapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.owgod.personasapp.data.entity.Persona
import com.owgod.personasapp.data.repository.PersonaRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class SortOrder {
    NOMBRE,
    CIUDAD
}

data class PersonaFormState(
    val nombre: String = "",
    val direccion: String = "",
    val calle: String = "",
    val codigoPostal: String = "",
    val ciudad: String = "",
    val estado: String = "",
    val nombreError: Boolean = false,
    val direccionError: Boolean = false,
    val calleError: Boolean = false,
    val codigoPostalError: Boolean = false,
    val ciudadError: Boolean = false,
    val estadoError: Boolean = false
)

@OptIn(ExperimentalCoroutinesApi::class)
class PersonaViewModel(private val repository: PersonaRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _sortOrder = MutableStateFlow(SortOrder.NOMBRE)
    val sortOrder: StateFlow<SortOrder> = _sortOrder.asStateFlow()

    val personas: StateFlow<List<Persona>> = combine(
        _searchQuery,
        _sortOrder
    ) { query, sort ->
        Pair(query, sort)
    }.flatMapLatest { (query, sort) ->
        if (query.isBlank()) {
            when (sort) {
                SortOrder.NOMBRE -> repository.getAllOrderByNombre()
                SortOrder.CIUDAD -> repository.getAllOrderByCiudad()
            }
        } else {
            repository.searchPersonas(query)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _formState = MutableStateFlow(PersonaFormState())
    val formState: StateFlow<PersonaFormState> = _formState.asStateFlow()

    private val _selectedPersona = MutableStateFlow<Persona?>(null)
    val selectedPersona: StateFlow<Persona?> = _selectedPersona.asStateFlow()

    private val _eventMessage = MutableStateFlow<String?>(null)
    val eventMessage: StateFlow<String?> = _eventMessage.asStateFlow()

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onSortOrderChanged(order: SortOrder) {
        _sortOrder.value = order
    }

    fun loadPersona(id: Long) {
        viewModelScope.launch {
            repository.getPersonaById(id).collect { persona ->
                persona?.let {
                    _selectedPersona.value = it
                    _formState.value = PersonaFormState(
                        nombre = it.nombre,
                        direccion = it.direccion,
                        calle = it.calle,
                        codigoPostal = it.codigoPostal,
                        ciudad = it.ciudad,
                        estado = it.estado
                    )
                }
            }
        }
    }

    fun updateFormField(field: String, value: String) {
        _formState.value = when (field) {
            "nombre" -> _formState.value.copy(nombre = value, nombreError = false)
            "direccion" -> _formState.value.copy(direccion = value, direccionError = false)
            "calle" -> _formState.value.copy(calle = value, calleError = false)
            "codigoPostal" -> _formState.value.copy(codigoPostal = value, codigoPostalError = false)
            "ciudad" -> _formState.value.copy(ciudad = value, ciudadError = false)
            "estado" -> _formState.value.copy(estado = value, estadoError = false)
            else -> _formState.value
        }
    }

    fun resetForm() {
        _formState.value = PersonaFormState()
        _selectedPersona.value = null
    }

    fun validateAndSave(personaId: Long?, onSuccess: () -> Unit) {
        val state = _formState.value
        val hasErrors = state.nombre.isBlank() || state.direccion.isBlank() ||
                state.calle.isBlank() || state.codigoPostal.isBlank() ||
                state.ciudad.isBlank() || state.estado.isBlank()

        if (hasErrors) {
            _formState.value = state.copy(
                nombreError = state.nombre.isBlank(),
                direccionError = state.direccion.isBlank(),
                calleError = state.calle.isBlank(),
                codigoPostalError = state.codigoPostal.isBlank(),
                ciudadError = state.ciudad.isBlank(),
                estadoError = state.estado.isBlank()
            )
            return
        }

        viewModelScope.launch {
            val persona = Persona(
                id = personaId ?: 0,
                nombre = state.nombre.trim(),
                direccion = state.direccion.trim(),
                calle = state.calle.trim(),
                codigoPostal = state.codigoPostal.trim(),
                ciudad = state.ciudad.trim(),
                estado = state.estado.trim()
            )
            if (personaId != null && personaId > 0) {
                repository.update(persona)
                _eventMessage.value = "Persona actualizada correctamente"
            } else {
                repository.insert(persona)
                _eventMessage.value = "Persona agregada correctamente"
            }
            onSuccess()
        }
    }

    fun deletePersona(persona: Persona, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.delete(persona)
            _eventMessage.value = "Persona eliminada correctamente"
            onSuccess()
        }
    }

    fun clearEventMessage() {
        _eventMessage.value = null
    }

    class Factory(private val repository: PersonaRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(PersonaViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return PersonaViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
