package com.owgod.personasapp.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "personas")
data class Persona(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "nombre")
    val nombre: String,

    @ColumnInfo(name = "direccion")
    val direccion: String,

    @ColumnInfo(name = "calle")
    val calle: String,

    @ColumnInfo(name = "codigo_postal")
    val codigoPostal: String,

    @ColumnInfo(name = "ciudad")
    val ciudad: String,

    @ColumnInfo(name = "estado")
    val estado: String
)
