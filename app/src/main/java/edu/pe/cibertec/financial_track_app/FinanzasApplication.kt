package edu.pe.cibertec.financial_track_app

import android.app.Application
import edu.pe.cibertec.financial_track_app.data.local.dao.CategoriaDao
import edu.pe.cibertec.financial_track_app.data.local.database.AppDatabase
import edu.pe.cibertec.financial_track_app.data.local.entity.CategoriaEntity
import edu.pe.cibertec.financial_track_app.data.repository.CategoriaRepository
import edu.pe.cibertec.financial_track_app.data.repository.GastoRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FinanzasApplication : Application() {

    private val database by lazy {
        AppDatabase.getDatabase(this)
    }

    val categoriaRepository by lazy {
        CategoriaRepository(database.categoriaDao())
    }

    val gastoRepository by lazy {
        GastoRepository(database.gastoDao())
    }

    private fun insertarCategoriasIniciales(dao: CategoriaDao) {
        val categorias = listOf(
            CategoriaEntity(nombreIcono = "🍽", nombre="Alimentación", color = "Verde", limiteMensual = 800.0),
            CategoriaEntity(nombreIcono = "🚌", nombre="Transporte", color = "Azul", limiteMensual = 300.0),
            CategoriaEntity(nombreIcono = "🎬", nombre="Entretenimiento", color = "Púrpura", limiteMensual = 200.0),
            CategoriaEntity(nombreIcono = "🏠", nombre="Vivienda", color = "Rojo", limiteMensual = 1500.0),
            CategoriaEntity(nombreIcono = "💊", nombre="Salud", color = "Rojo", limiteMensual = 400.0),
            CategoriaEntity(nombreIcono = "☕", nombre="Café/Bebidas", color = "Café", limiteMensual = 150.0),
            CategoriaEntity(nombreIcono = "🛒", nombre="Compras ", color = "Naranja", limiteMensual = 500.0),
            CategoriaEntity(nombreIcono = "📦", nombre="Otros", color = "Gris", limiteMensual = 300.0)
        )
        CoroutineScope(Dispatchers.IO).launch {
            categorias.forEach { dao.insert(it) }
        }
    }

    override fun onCreate() {
        super.onCreate()
        insertarCategoriasSoloSiNoExisten(database.categoriaDao())
    }

    private fun insertarCategoriasSoloSiNoExisten(dao: CategoriaDao) {
        CoroutineScope(Dispatchers.IO).launch {

            val count = dao.getTotalCategorias()
            if (count == 0) {
                val categorias = listOf(
                    CategoriaEntity(nombreIcono = "🍽", nombre = "Alimentación", color = "Verde", limiteMensual = 800.0),
                    CategoriaEntity(nombreIcono = "🚌", nombre = "Transporte", color = "Azul", limiteMensual = 300.0),
                    CategoriaEntity(nombreIcono = "🎬", nombre = "Entretenimiento", color = "Púrpura", limiteMensual = 200.0),
                    CategoriaEntity(nombreIcono = "🏠", nombre = "Vivienda", color = "Rojo", limiteMensual = 1500.0),
                    CategoriaEntity(nombreIcono = "💊", nombre = "Salud", color = "Rojo", limiteMensual = 400.0),
                    CategoriaEntity(nombreIcono = "☕", nombre = "Café/Bebidas", color = "Café", limiteMensual = 150.0),
                    CategoriaEntity(nombreIcono = "🛒", nombre = "Compras", color = "Naranja", limiteMensual = 500.0),
                    CategoriaEntity(nombreIcono = "📦", nombre = "Otros", color = "Gris", limiteMensual = 300.0)
                )
                categorias.forEach { dao.insert(it) }
            }
        }
    }
}
