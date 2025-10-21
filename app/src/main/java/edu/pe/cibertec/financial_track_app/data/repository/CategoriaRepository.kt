package edu.pe.cibertec.financial_track_app.data.repository

import edu.pe.cibertec.financial_track_app.data.local.dao.CategoriaDao
import edu.pe.cibertec.financial_track_app.data.local.entity.CategoriaEntity
import kotlinx.coroutines.flow.Flow

class CategoriaRepository(private val categoriaDao: CategoriaDao) {

    fun obtenerTodasLasCategorias(): Flow<List<CategoriaEntity>> {
        return categoriaDao.getAllCategorias()
    }
}
