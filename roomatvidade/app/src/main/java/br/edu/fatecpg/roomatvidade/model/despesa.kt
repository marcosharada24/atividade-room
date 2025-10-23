package br.edu.fatecpg.atividaderoom.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

@Entity(tableName = "despesas")
data class Despesa(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val descricao: String,
    val valor: Double,
    val categoria: String,
    val data: Date? // armazena timestamp em milissegundos
)
