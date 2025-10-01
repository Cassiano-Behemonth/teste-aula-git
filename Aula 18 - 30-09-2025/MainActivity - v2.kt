package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
        listaFilmes = buscarFilmes(filmesDAO)
    }

    Card (
        modifier = Modifier.fillMaxWidth().border(1.dp, Color.Black)
    ) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = nome,
                label = { Text(text = "Nome do Filme") },
                onValueChange = { nome = it }
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = desc,
                label = { Text(text = "Descricao") },
                onValueChange = { desc = it }
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {

                    if(nome.isNotBlank() && desc.isNotBlank()){
                        CoroutineScope(Dispatchers.IO).launch {
                            inserirFilme(nome, desc, filmesDAO)
                            listaFilmes = buscarFilmes(filmesDAO)
                            nome = ""
                            desc = ""
                        }
                    }

                }
            ) {
                Text(text = "Adicionar Filme")
            }

        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(){
            items(listaFilmes){
                fil ->
                CardFilme(fil.id, fil.nome, fil.desc)
            }
        }

    }

}



@Preview
@Composable
fun CardFilme(id: Int=0, nome:String="Teste", desc:String="legal"){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(5.dp)
            .border(1.dp, Color.Black)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(text = "$id", style = MaterialTheme.typography.bodySmall)
            Column {
                Text(text = nome, style = MaterialTheme.typography.titleLarge)
                Text(text = desc, style = MaterialTheme.typography.titleMedium)
            }
            Icon(imageVector = Icons.Default.Edit, contentDescription = "")
            Icon(imageVector = Icons.Default.Clear, contentDescription = "")
        }
    }
}


suspend fun inserirFilme(nome: String, desc: String, filmesDAO: FilmesDAO){
    try {
        Log.d("TESTE", "Add: $nome - $desc")
        filmesDAO.inserir(Filmes(nome = nome, desc = desc))
    }catch (e: Exception){
        Log.e("Erro ao Adicionar", "${e.message}")
    }
}

suspend fun buscarFilmes(filmesDAO: FilmesDAO): List<Filmes> {
    return try {
        filmesDAO.buscarTodos()
    }catch (e: Exception){
        Log.e("Erro ao Buscar", "${e.message}")
        emptyList()
    }
}