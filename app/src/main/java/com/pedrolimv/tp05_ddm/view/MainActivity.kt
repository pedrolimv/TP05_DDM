package com.pedrolimv.tp05_ddm.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RatingBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.pedrolimv.tp05_ddm.R
import com.pedrolimv.tp05_ddm.model.Filme
import com.pedrolimv.tp05_ddm.model.FilmeDaoImpl

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    private val dao = FilmeDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtTitulo = findViewById<EditText>(R.id.edt_Titulo)
        val ckbAcao = findViewById<CheckBox>(R.id.ckb_Acao)
        val ckbComedia = findViewById<CheckBox>(R.id.ckb_Comedia)
        val ckbDrama = findViewById<CheckBox>(R.id.ckb_Drama)
        val ckbFiccao = findViewById<CheckBox>(R.id.ckb_Ficcao)
        val ckbTerror = findViewById<CheckBox>(R.id.ckb_Terror)
        val ckbRomance = findViewById<CheckBox>(R.id.ckb_Romance)
        val ckbAnimacao = findViewById<CheckBox>(R.id.ckb_Animacao)
        val ckbFantasia = findViewById<CheckBox>(R.id.ckb_Fantasia)
        val rtbAvaliacao = findViewById<RatingBar>(R.id.rtb_Avaliacao)
        val btnCadastar = findViewById<Button>(R.id.btn_Cadastrar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_Avanca)

        btnCadastar.setOnClickListener{
            val titulo = edtTitulo.text.toString()

            val generosSelecionados = mutableListOf<String>()

            if (ckbAcao.isChecked) generosSelecionados.add("Ação")
            if (ckbComedia.isChecked) generosSelecionados.add("Comédia")
            if (ckbDrama.isChecked) generosSelecionados.add("Drama")
            if (ckbFiccao.isChecked) generosSelecionados.add("Ficção")
            if (ckbTerror.isChecked) generosSelecionados.add("Terror")
            if (ckbRomance.isChecked) generosSelecionados.add("Romance")
            if (ckbAnimacao.isChecked) generosSelecionados.add("Animação")
            if (ckbFantasia.isChecked) generosSelecionados.add("Fantasia")

            val avaliacao = rtbAvaliacao.rating.toString()

            // Cria o objeto Filme
            val filme = Filme(
                titulo = titulo,
                genero = generosSelecionados.toTypedArray(),
                avaliacao = avaliacao
            )
            dao.adicionarFilme(filme)
            mostrarToast("Filme cadastrado com sucesso!")
            edtTitulo.text.clear()
            rtbAvaliacao.rating = 0f
            ckbAcao.isChecked = false
            ckbComedia.isChecked = false
            ckbDrama.isChecked = false
            ckbFiccao.isChecked = false
            ckbTerror.isChecked = false
            ckbRomance.isChecked = false
            ckbAnimacao.isChecked = false
            ckbFantasia.isChecked = false
            edtTitulo.requestFocus()
        }

        fabAvanca.setOnClickListener {
            val intent = Intent(this, ListaFilmesActivity::class.java)
            startActivity(intent)
        }
    }
    fun mostrarToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
    }
}