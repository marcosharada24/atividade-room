package br.edu.fatecpg.atividaderoom.view

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import br.edu.fatecpg.atividaderoom.model.Despesa
import br.edu.fatecpg.roomatividade.R
import java.text.SimpleDateFormat
import java.util.*

class AdicionarEditarDespesaActivity : AppCompatActivity() {

    private val despesaViewModel: DespesaViewModel by viewModels()
    private var despesaAtual: Despesa? = null

    private lateinit var editTextDescricao: EditText
    private lateinit var editTextValor: EditText
    private lateinit var spinnerCategoria: Spinner
    private lateinit var editTextData: EditText
    private lateinit var buttonSalvar: Button
    private lateinit var buttonExcluir: Button

    private val categorias = listOf("Alimentação", "Transporte", "Lazer", "Contas", "Outros")
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adicionar_editar_despesa)

        // Inicializa views
        editTextDescricao = findViewById(R.id.editTextDescricao)
        editTextValor = findViewById(R.id.editTextValor)
        spinnerCategoria = findViewById(R.id.spinnerCategoria)
        editTextData = findViewById(R.id.editTextData)
        buttonSalvar = findViewById(R.id.buttonSalvar)
        buttonExcluir = findViewById(R.id.buttonExcluir)

        // Configura spinner de categoria
        spinnerCategoria.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categorias)

        // Seleção de data
        editTextData.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(this,
                { _, ano, mes, dia ->
                    calendar.set(ano, mes, dia)
                    editTextData.setText(dateFormat.format(calendar.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // Verifica se veio despesaId (edição)
        val despesaId = intent.getLongExtra("despesaId", -1L)
        if (despesaId != -1L) {
            // Carrega despesa para edição
            despesaViewModel.despesas.observe(this) { lista ->
                despesaAtual = lista.find { it.id.toLong() == despesaId }
                despesaAtual?.let { preencherCampos(it) }
            }
            buttonExcluir.visibility = Button.VISIBLE
        }

        // Salvar despesa
        buttonSalvar.setOnClickListener { salvarDespesa() }

        // Excluir despesa
        buttonExcluir.setOnClickListener { excluirDespesa() }
    }

    private fun preencherCampos(despesa: Despesa) {
        editTextDescricao.setText(despesa.descricao)
        editTextValor.setText(despesa.valor.toString())
        spinnerCategoria.setSelection(categorias.indexOf(despesa.categoria))
        editTextData.setText(dateFormat.format(despesa.data))
    }

    private fun salvarDespesa() {
        val descricao = editTextDescricao.text.toString().trim()
        val valor = editTextValor.text.toString().toDoubleOrNull()
        val categoria = spinnerCategoria.selectedItem.toString()
        val data = dateFormat.parse(editTextData.text.toString())

        if (descricao.isEmpty() || valor == null || data == null) {
            Toast.makeText(this, "Preencha todos os campos corretamente", Toast.LENGTH_SHORT).show()
            return
        }

        val despesa = despesaAtual?.copy(
            descricao = descricao,
            valor = valor,
            categoria = categoria,
            data = data
        ) ?: Despesa(0, descricao, valor, categoria, data)

        despesaViewModel.salvarDespesa(despesa)
        finish() // Volta para MainActivity
    }

    private fun excluirDespesa() {
        despesaAtual?.let { despesa ->
            AlertDialog.Builder(this)
                .setTitle("Confirmação")
                .setMessage("Deseja realmente excluir esta despesa?")
                .setPositiveButton("Sim") { _, _ ->
                    despesaViewModel.excluirDespesa(despesa)
                    finish()
                }
                .setNegativeButton("Não", null)
                .show()
        }
    }
}
