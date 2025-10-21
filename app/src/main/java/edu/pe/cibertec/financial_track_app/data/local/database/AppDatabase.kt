package edu.pe.cibertec.financial_track_app.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import edu.pe.cibertec.financial_track_app.data.local.dao.CategoriaDao
import edu.pe.cibertec.financial_track_app.data.local.dao.GastoDao
import edu.pe.cibertec.financial_track_app.data.local.entity.CategoriaEntity
import edu.pe.cibertec.financial_track_app.data.local.entity.GastoEntity

@Database(
    entities = [
        CategoriaEntity::class,
        GastoEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun categoriaDao(): CategoriaDao
    abstract fun gastoDao(): GastoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "finanzas_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
