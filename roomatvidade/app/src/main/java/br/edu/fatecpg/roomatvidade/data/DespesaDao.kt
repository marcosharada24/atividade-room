package br.edu.fatecpg.atividaderoom.dao

import androidx.room.*
import br.edu.fatecpg.atividaderoom.model.Despesa

@Dao
interface DespesaDao {

    @Query("SELECT * FROM despesas ORDER BY data DESC")
    suspend fun getTodasDespesas(): List<Despesa>

    @Insert
    suspend fun inserir(despesa: Despesa)

    @Update
    suspend fun atualizar(despesa: Despesa)

    @Delete
    suspend fun excluir(despesa: Despesa)
}
