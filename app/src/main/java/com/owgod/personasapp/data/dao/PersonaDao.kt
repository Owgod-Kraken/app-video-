package com.owgod.personasapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.owgod.personasapp.data.entity.Persona
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(persona: Persona): Long

    @Update
    suspend fun update(persona: Persona)

    @Delete
    suspend fun delete(persona: Persona)

    @Query("SELECT * FROM personas ORDER BY nombre ASC")
    fun getAll(): Flow<List<Persona>>

    @Query("SELECT * FROM personas WHERE id = :id")
    fun getById(id: Long): Flow<Persona?>

    @Query("SELECT * FROM personas WHERE nombre LIKE '%' || :query || '%' OR ciudad LIKE '%' || :query || '%' OR estado LIKE '%' || :query || '%' ORDER BY nombre ASC")
    fun search(query: String): Flow<List<Persona>>

    @Query("SELECT * FROM personas ORDER BY nombre ASC")
    fun getAllOrderByNombre(): Flow<List<Persona>>

    @Query("SELECT * FROM personas ORDER BY ciudad ASC")
    fun getAllOrderByCiudad(): Flow<List<Persona>>
}
