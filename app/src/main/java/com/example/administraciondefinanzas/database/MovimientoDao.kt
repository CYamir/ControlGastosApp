package com.example.administraciondefinanzas.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MovimientoDao {

    @Insert
    fun insertarMovimiento(movimiento: Movimiento)

    @Delete
    fun borrarMovimiento(movimiento: Movimiento)

    // ¡Le quitamos el "suspend" a esta función también!
    @Query("SELECT * FROM tabla_movimientos ORDER BY fecha DESC")
    fun obtenerTodosLosMovimientos(): List<Movimiento>

}