package br.edu.fatecpg.atividaderoom.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.atividaderoom.R
import br.edu.fatecpg.atividaderoom.model.Despesa
import br.edu.fatecpg.roomatividade.R
import br.edu.fatecpg.roomatvidade.R

class DespesaAdapter(
    private var lista: List<Despesa>,
    private val onClick: (Despesa) -> Unit
) : RecyclerView.Adapter<DespesaAdapter.DespesaViewHolder>() {

    inner class DespesaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDescricao: TextView = itemView.findViewById(R.id.tvDescricao)
        val tvValor: TextView = itemView.findViewById(R.id.tvValor)
        val tvData: TextView = itemView.findViewById(R.id.tvData)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DespesaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_despesa, parent, false)
        return DespesaViewHolder(view)
    }

    override fun onBindViewHolder(holder: DespesaViewHolder, position: Int) {
        val despesa = lista[position]
        holder.tvDescricao.text = despesa.descricao
        holder.tvValor.text = "R$ %.2f".format(despesa.valor)
        holder.tvData.text = despesa.data

        holder.itemView.setOnClickListener { onClick(despesa) }
    }

    override fun getItemCount(): Int = lista.size

    fun atualizarLista(novaLista: List<Despesa>) {
        lista = novaLista.sortedByDescending { it.data } // Mais recente primeiro
        notifyDataSetChanged()
    }
}
