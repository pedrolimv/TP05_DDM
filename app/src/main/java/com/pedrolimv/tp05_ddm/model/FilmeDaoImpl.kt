package com.pedrolimv.tp05_ddm.model

class FilmeDaoImpl:FilmeDao {
    companion object {
        val filmes = mutableListOf<Filme>()
    }

    override fun adicionarFilme(filme: Filme) {
        filmes.add(filme)
    }

    override fun obterFilmes(): List<Filme> {
        return filmes
    }
}