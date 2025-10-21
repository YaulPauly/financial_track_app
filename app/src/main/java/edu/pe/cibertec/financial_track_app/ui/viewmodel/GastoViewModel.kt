package edu.pe.cibertec.financial_track_app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.pe.cibertec.financial_track_app.data.local.entity.GastoEntity
import edu.pe.cibertec.financial_track_app.data.repository.CategoriaRepository
import edu.pe.cibertec.financial_track_app.data.repository.GastoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GastoViewModel(
    private val gastoRepository: GastoRepository,
    private val categoriaRepository: CategoriaRepository
) : ViewModel() {

    private val _gastos = MutableStateFlow<List<GastoEntity>>(emptyList())
    val gastos: StateFlow<List<GastoEntity>> = _gastos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        observarGastos()
    }

    private fun observarGastos() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                gastoRepository.obtenerTodosLosGastos().collect { lista ->
                    _gastos.value = lista
                    _isLoading.value = false
                }
            } catch (e: Exception) {
                _error.value = "Error al cargar gastos: ${e.message}"
                _isLoading.value = false
            }
        }
    }

    fun insertarGasto(monto: Double, descripcion: String?, fecha: String, categoriaId: Int) {
        viewModelScope.launch {
            try {
                gastoRepository.insertarGasto(
                    GastoEntity(
                        monto = monto,
                        descripcion = descripcion,
                        fecha = fecha,
                        categoriaId = categoriaId
                    )
                )
                // No es necesario llamar cargarGastos() porque el Flow se actualiza automáticamente
            } catch (e: Exception) {
                _error.value = "Error al guardar gasto: ${e.message}"
            }
        }
    }

    fun eliminarGasto(gasto: GastoEntity) {
        viewModelScope.launch {
            try {
                gastoRepository.eliminarGasto(gasto)
                // No es necesario llamar cargarGastos() porque el Flow se actualiza automáticamente
            } catch (e: Exception) {
                _error.value = "Error al eliminar gasto: ${e.message}"
            }
        }
    }

    val categorias = categoriaRepository.obtenerTodasLasCategorias()

    suspend fun getTotalMesPorCategoria(categoriaId: Int): Double {
        return gastoRepository.getTotalDelMesPorCategoria(categoriaId)
    }
}