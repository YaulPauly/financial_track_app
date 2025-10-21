package edu.pe.cibertec.financial_track_app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import edu.pe.cibertec.financial_track_app.data.repository.CategoriaRepository
import edu.pe.cibertec.financial_track_app.data.repository.GastoRepository

/**
 * ViewModelFactory personalizado que permite inyectar
 * repositorios en nuestros ViewModels.
 */
class ViewModelFactory(
    private val gastoRepository: GastoRepository,
    private val categoriaRepository: CategoriaRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(GastoViewModel::class.java) -> {
                GastoViewModel(
                    gastoRepository = gastoRepository,
                    categoriaRepository = categoriaRepository
                ) as T
            }

            else -> throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
        }
    }
}
