package com.pedrolimv.tp05_ddm.adapter

import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.pedrolimv.tp05_ddm.R
import com.pedrolimv.tp05_ddm.model.Filme

class FilmeAdapter(private val filmes: List<Filme>) :
        RecyclerView.Adapter<FilmeAdapter.ViewHolder>()
{
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txvTitulo = itemView.findViewById<TextView>(R.id.txv_titulo)
        val txvGenero = itemView.findViewById<TextView>(R.id.txv_Genero)
        val txvAvaliacao = itemView.findViewById<TextView>(R.id.txv_Avaliacao)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_filme, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return filmes.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val filme = filmes[position]
        holder.txvTitulo.text = filme.titulo
        holder.txvGenero.text = filme.genero.joinToString(" - ")
        holder.txvAvaliacao.text = filme.avaliacao
    }
}