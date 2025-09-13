package com.pedrolimv.tp05_ddm.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.pedrolimv.tp05_ddm.R
import com.pedrolimv.tp05_ddm.adapter.FilmeAdapter
import com.pedrolimv.tp05_ddm.model.FilmeDaoImpl

class ListaFilmesActivity : AppCompatActivity(R.layout.activity_lista_filmes) {

    private val dao = FilmeDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val rvListaFilme = findViewById<RecyclerView>(R.id.rv_ListaFilme)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_Volta)

        val listaFilmes = dao.obterFilmes()
        rvListaFilme.layoutManager = LinearLayoutManager(this)
        rvListaFilme.adapter = FilmeAdapter(listaFilmes)

        fabVolta.setOnClickListener {
            finish()
        }
    }
}