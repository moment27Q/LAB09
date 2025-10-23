package com.cohaila.lab10.data.model
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "instructor")
data class Instructor(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val apellido: String,
    val horasDictadas: Int,
    val pagoPorHora: Double
)