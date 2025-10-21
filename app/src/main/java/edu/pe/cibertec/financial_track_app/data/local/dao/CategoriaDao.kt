package edu.pe.cibertec.financial_track_app.data.local.dao

import androidx.room.*
import edu.pe.cibertec.financial_track_app.data.local.entity.CategoriaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoriaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(categoria: CategoriaEntity): Long

    @Query("SELECT * FROM categorias")
    fun getAllCategorias(): Flow<List<CategoriaEntity>>

    @Query("SELECT * FROM categorias WHERE id = :id")
    suspend fun getCategoriaById(id: Int): CategoriaEntity?

    @Query("SELECT limiteMensual FROM categorias WHERE id = :id")
    suspend fun getLimiteMensual(id: Int): Double?

    @Query("SELECT COUNT(*) FROM categorias")
    suspend fun getTotalCategorias(): Int
}
