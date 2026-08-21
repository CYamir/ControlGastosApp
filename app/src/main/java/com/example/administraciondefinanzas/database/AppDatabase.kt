package com.example.administraciondefinanzas.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Aquí conectamos la tabla (Movimiento) con la base de datos. Si en el futuro agregas tablas (como Cuotas), se añaden aquí.
@Database(entities = [Movimiento::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // Le decimos a la base de datos qué "control remoto" debe usar
    abstract fun movimientoDao(): MovimientoDao

    // Usamos un "companion object" para crear un patrón llamado Singleton
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            // Si la base de datos ya existe, la devuelve. Si no existe, la crea.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "finanzas_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}