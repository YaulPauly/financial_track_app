package edu.pe.cibertec.financial_track_app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categorias")
data class CategoriaEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int=0,
    val nombreIcono: String,
    val nombre: String,
    val color: String,
    val limiteMensual: Double
)