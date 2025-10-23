package br.edu.fatecpg.atividaderoom.view

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import br.edu.fatecpg.atividaderoom.data.AppDatabase
import br.edu.fatecpg.atividaderoom.model.Despesa
import kotlinx.coroutines.launch

class DespesaViewModel(application: Application) : AndroidViewModel(application) {

    private val despesaDao = AppDatabase.getDatabase(application).despesaDao()

    private val _despesas = MutableLiveData<List<Despesa>>()
    val despesas: LiveData<List<Despesa>> get() = _despesas

    fun carregarDespesas() {
        viewModelScope.launch {
            _despesas.postValue(despesaDao.getTodasDespesas())
        }
    }

    fun salvarDespesa(despesa: Despesa) {
        viewModelScope.launch {
            despesaDao.inserir(despesa)
            carregarDespesas()
        }
    }

    fun atualizarDespesa(despesa: Despesa) {
        viewModelScope.launch {
            despesaDao.atualizar(despesa)
            carregarDespesas()
        }
    }

    fun excluirDespesa(despesa: Despesa) {
        viewModelScope.launch {
            despesaDao.excluir(despesa)
            carregarDespesas()
        }
    }
}
