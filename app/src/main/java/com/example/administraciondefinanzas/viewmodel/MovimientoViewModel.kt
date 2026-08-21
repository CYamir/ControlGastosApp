package com.example.administraciondefinanzas.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.administraciondefinanzas.database.Movimiento
import com.example.administraciondefinanzas.database.MovimientoDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MovimientoViewModel(private val dao: MovimientoDao) : ViewModel() {

    val movimientos = MutableLiveData<List<Movimiento>>()

    // ¡Aquí está la magia! Ahora la función recibe los 7 datos completos
    fun guardarMovimiento(
        nombre: String,
        monto: Double,
        tipo: String,
        fecha: Long,
        esACuotas: Boolean,
        cantidadCuotas: Int,
        porcentajeInteres: Double
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val nuevoMovimiento = Movimiento(
                nombre = nombre,
                monto = monto,
                tipo = tipo,
                fecha = fecha,
                esACuotas = esACuotas,
                cantidadCuotas = cantidadCuotas,
                porcentajeInteres = porcentajeInteres
            )
            dao.insertarMovimiento(nuevoMovimiento)
        }
    }

    fun cargarMovimientos() {
        viewModelScope.launch(Dispatchers.IO) {
            val lista = dao.obtenerTodosLosMovimientos()
            movimientos.postValue(lista)
        }
    }
}

class MovimientoViewModelFactory(private val dao: MovimientoDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MovimientoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MovimientoViewModel(dao) as T
        }
        throw IllegalArgumentException("Clase ViewModel desconocida")
    }
}