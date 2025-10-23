package br.edu.fatecpg.atividaderoom.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import br.edu.fatecpg.atividaderoom.dao.DespesaDao
import br.edu.fatecpg.atividaderoom.model.Despesa

@Database(entities = [Despesa::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun despesaDao(): DespesaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "despesas_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
