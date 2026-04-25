package com.owgod.personasapp.data.repository

import com.owgod.personasapp.data.dao.PersonaDao
import com.owgod.personasapp.data.entity.Persona
import kotlinx.coroutines.flow.Flow

class PersonaRepository(private val personaDao: PersonaDao) {

    val allPersonas: Flow<List<Persona>> = personaDao.getAll()

    fun getPersonaById(id: Long): Flow<Persona?> = personaDao.getById(id)

    fun searchPersonas(query: String): Flow<List<Persona>> = personaDao.search(query)

    fun getAllOrderByNombre(): Flow<List<Persona>> = personaDao.getAllOrderByNombre()

    fun getAllOrderByCiudad(): Flow<List<Persona>> = personaDao.getAllOrderByCiudad()

    suspend fun insert(persona: Persona): Long = personaDao.insert(persona)

    suspend fun update(persona: Persona) = personaDao.update(persona)

    suspend fun delete(persona: Persona) = personaDao.delete(persona)
}
