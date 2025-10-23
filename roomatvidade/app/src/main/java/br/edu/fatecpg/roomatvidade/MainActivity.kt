package br.edu.fatecpg.atividaderoom.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import br.edu.fatecpg.atividaderoom.adapter.DespesaAdapter
import br.edu.fatecpg.roomatividade.R

class MainActivity : AppCompatActivity() {

    private val despesaViewModel: DespesaViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: DespesaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewDespesas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = DespesaAdapter(emptyList()) { despesa ->
            val intent = Intent(this, AdicionarEditarDespesaActivity::class.java)
            intent.putExtra("despesaId", despesa.id)
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        despesaViewModel.despesas.observe(this) { lista ->
            adapter.atualizarLista(lista)
        }

        despesaViewModel.carregarDespesas()

        findViewById<FloatingActionButton>(R.id.fabAdicionarDespesa).setOnClickListener {
            val intent = Intent(this, AdicionarEditarDespesaActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        despesaViewModel.carregarDespesas()
    }
}
