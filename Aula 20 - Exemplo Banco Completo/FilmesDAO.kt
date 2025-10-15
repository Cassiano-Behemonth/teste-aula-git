package com.empresa.bancoosorio

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface FilmesDAO{

    @Insert
    suspend fun inserir(filme: Filmes)

    @Query("SELECT * FROM filmes")
    suspend fun buscarTodos() : List<Filmes>

    @Delete
    suspend fun deletar(filmes: Filmes)

    @Update
    suspend fun atualizar(filmes: Filmes)

}
