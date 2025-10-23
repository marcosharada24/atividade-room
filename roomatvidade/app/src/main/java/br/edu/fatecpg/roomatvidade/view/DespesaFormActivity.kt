package br.edu.fatecpg.atividaderoom.view

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import br.edu.fatecpg.atividaderoom.databinding.ActivityDespesaFormBinding
import br.edu.fatecpg.atividaderoom.model.Despesa
import java.text.SimpleDateFormat
import java.util.*

class DespesaFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDespesaFormBinding
    private val despesaViewModel: DespesaViewModel by viewModels()
    private var despesaEdit: Despesa? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDespesaFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar Spinner de categorias
        val categorias = listOf("Alimentação", "Transporte", "Lazer", "Contas", "Outros")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategoria.adapter = spinnerAdapter

        // Configurar DatePicker
        binding.editData.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, ano, mes, dia ->
                    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    calendar.set(ano, mes, dia)
                    binding.editData.setText(sdf.format(calendar.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // Verificar se é edição
        val despesaId = intent.getIntExtra("despesa_id", -1)
        if (despesaId != -1) {
            // Carregar despesa do banco
            despesaViewModel.despesas.observe(this) { lista ->
                despesaEdit = lista.find { it.id == despesaId }
                despesaEdit?.let { preencherCampos(it) }
            }
            binding.btnExcluirDespesa.isEnabled = true
        } else {
            binding.btnExcluirDespesa.isEnabled = false
        }

        // Botão Salvar
        binding.btnSalvarDespesa.setOnClickListener { salvarDespesa() }

        // Botão Excluir
        binding.btnExcluirDespesa.setOnClickListener { excluirDespesa() }
    }

    private fun preencherCampos(despesa: Despesa) {
        binding.editDescricao.setText(despesa.descricao)
        binding.editValor.setText(despesa.valor.toString())
        binding.editData.setText(despesa.data)
        val pos = (binding.spinnerCategoria.adapter as ArrayAdapter<String>)
            .getPosition(despesa.categoria)
        binding.spinnerCategoria.setSelection(pos)
    }

    private fun salvarDespesa() {
        val descricao = binding.editDescricao.text.toString().trim()
        val valorStr = binding.editValor.text.toString().trim()
        val categoria = binding.spinnerCategoria.selectedItem.toString()
        val data = binding.editData.text.toString().trim()

        if (descricao.isEmpty() || valorStr.isEmpty() || data.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos obrigatórios", Toast.LENGTH_SHORT).show()
            return
        }

        val valor = valorStr.toDoubleOrNull()
        if (valor == null) {
            Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show()
            return
        }

        val despesa = despesaEdit?.copy(
            descricao = descricao,
            valor = valor,
            categoria = categoria,
            data = data
        ) ?: Despesa(
            descricao = descricao,
            valor = valor,
            categoria = categoria,
            data = data
        )

        if (despesaEdit != null) {
            despesaViewModel.atualizarDespesa(despesa)
        } else {
            despesaViewModel.salvarDespesa(despesa)
        }

        finish() // volta para MainActivity
    }

    private fun excluirDespesa() {
        despesaEdit?.let {
            despesaViewModel.excluirDespesa(it)
            finish()
        }
    }
}
