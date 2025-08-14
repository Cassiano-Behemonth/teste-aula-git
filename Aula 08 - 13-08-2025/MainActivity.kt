package com.example.myapplication

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                // primeiraTela()
                // telaBotao()
                telaFormulario()
            }
        }
    }
}

@Preview
@Composable
fun telaBotao(){

    // var contador = 10
    val contador = remember {
        mutableStateOf(0)
    }

    Surface(
        modifier = Modifier
            .width(300.dp)
            .height(100.dp)
    ) {
        Column {
            Text(text = "Apertou ${contador.value}")
            Button(onClick = {
                contador.value += 1
                Log.d("OI", "Apertou o Botao! $contador")
            }) {
                Text(text = "Contar")
            }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun telaFormulario(){

    var textinho = remember {
        mutableStateOf("email")
    }

    Surface(
        modifier = Modifier
            .width(300.dp)
            .height(100.dp)
    ) {

        Column {
            TextField(
                value = textinho.value,
                onValueChange = {
                    textinho.value = it
                }
            )

            Button(onClick = { /*TODO*/ }) {
                Text(text = "Cadastrar")
            }
        }

    }
}



@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
//@Preview(showBackground = true)
@Composable
fun primeiraTela() {

    Scaffold {
        Column {
            Row {
                nota("Titulo", "DEsc", Color.Blue)
                nota("Titulo", "DEsc", Color.Cyan)
            }
            Row {
                nota("Titulo", "DEsc", Color.Yellow)
                nota("Titulo", "DEsc", Color.Green)
            }
        }
    }

}


@Composable
fun nota(titulo: String, desc: String, cor: Color){
    Surface(
        color = cor,
        modifier = Modifier
            .width(200.dp)
            .height(200.dp),
        border = BorderStroke(5.dp, Color.LightGray),
        tonalElevation = 5.dp,
        shadowElevation = 5.dp
    ) {
        Column {
            Text(text = titulo,style = MaterialTheme.typography.titleLarge)
            Text(text = desc,style = MaterialTheme.typography.bodyMedium)
        }
    }
}
