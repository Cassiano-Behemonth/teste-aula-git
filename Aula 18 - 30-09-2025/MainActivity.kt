package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TelaCriarFilme()
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun TelaCriarFilme(){

    var nome by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var listaFilmes by remember {
        mutableStateOf<List<Filmes>>(emptyList())
    }

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val filmesDAO = db.filmesDAO()

    LaunchedEffect(Unit){
        listaFilmes = filmesDAO.buscarTodos()
    }

    Column {

        TextField(
            value = nome,
            label = { Text(text = "Nome do Filme") },
            onValueChange = { nome = it }
        )

        TextField(
            value = desc,
            label = { Text(text = "Descricao") },
            onValueChange = { desc = it }
        )

        Button(
            onClick = {

                if(nome.isNotBlank() && desc.isNotBlank()){
                    CoroutineScope(Dispatchers.IO).launch {
                        Log.d("TESTE", "Add: $nome - $desc")
                        filmesDAO.inserir(Filmes(nome = nome, desc = desc))
                        listaFilmes = filmesDAO.buscarTodos()
                    }
                }

            }
        ) {
            Text(text = "Adicionar Filme")
        }

        LazyColumn(){
            items(listaFilmes){
                fil ->
                Text(text = "${fil.nome} - ${fil.desc}")
            }
        }

    }

}