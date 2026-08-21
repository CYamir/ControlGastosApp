package com.example.administraciondefinanzas.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_movimientos")
data class Movimiento(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val monto: Double,
    val tipo: String, // Aquí guardaremos textos como "Ingreso" o "Egreso"
    val fecha: Long,   // Guardamos la fecha en milisegundos (es el estándar en bases de datos y facilita los cálculos de cuotas)
    val esACuotas: Boolean = false,
    val cantidadCuotas: Int = 1,
    val porcentajeInteres: Double = 0.0
)