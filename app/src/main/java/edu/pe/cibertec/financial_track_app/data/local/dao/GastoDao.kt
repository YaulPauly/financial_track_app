package edu.pe.cibertec.financial_track_app.data.local.dao

import androidx.room.*
import edu.pe.cibertec.financial_track_app.data.local.entity.GastoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GastoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(gasto: GastoEntity): Long

    @Update
    suspend fun update(gasto: GastoEntity)

    @Delete
    suspend fun delete(gasto: GastoEntity)

    @Query("SELECT * FROM gastos ORDER BY fecha DESC, id DESC")
    fun getAllGastos(): Flow<List<GastoEntity>>

    @Query("SELECT * FROM gastos WHERE id = :id")
    suspend fun getGastoById(id: Int): GastoEntity?

    @Query("SELECT * FROM gastos WHERE categoriaId = :categoriaId ORDER BY fecha DESC")
    fun getGastosByCategoria(categoriaId: Int): Flow<List<GastoEntity>>

    @Query("SELECT SUM(monto) FROM gastos WHERE categoriaId = :categoriaId")
    suspend fun getTotalPorCategoria(categoriaId: Int): Double?

    @Query("SELECT SUM(monto) FROM gastos")
    suspend fun getTotalGeneral(): Double?

    @Query("""
        SELECT SUM(monto) 
        FROM gastos 
        WHERE categoriaId = :categoriaId 
          AND strftime('%m', fecha) = strftime('%m', 'now') 
          AND strftime('%Y', fecha) = strftime('%Y', 'now')
    """)
    suspend fun getTotalDelMesPorCategoria(categoriaId: Int): Double?
}
