package com.empresa.bancoosorio

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FilmesDAO{

    @Insert
    fun inserir(filme: Filmes)

    @Query("SELECT * FROM filmes")
    fun buscarTodos() : List<Filmes>
}
