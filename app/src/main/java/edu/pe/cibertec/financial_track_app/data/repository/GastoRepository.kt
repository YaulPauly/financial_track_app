package edu.pe.cibertec.financial_track_app.data.repository

import edu.pe.cibertec.financial_track_app.data.local.dao.GastoDao
import edu.pe.cibertec.financial_track_app.data.local.entity.GastoEntity
import kotlinx.coroutines.flow.Flow

class GastoRepository(private val gastoDao: GastoDao) {

    suspend fun insertarGasto(gasto: GastoEntity): Long {
        return gastoDao.insert(gasto)
    }

    suspend fun eliminarGasto(gasto: GastoEntity) {
        gastoDao.delete(gasto)
    }

    fun obtenerTodosLosGastos(): Flow<List<GastoEntity>> {
        return gastoDao.getAllGastos()
    }

    suspend fun getTotalDelMesPorCategoria(categoriaId: Int): Double {
        return gastoDao.getTotalDelMesPorCategoria(categoriaId) ?: 0.0
    }
}
