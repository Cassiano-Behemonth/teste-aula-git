package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TelaPerfil(){

    Surface(
        modifier = Modifier.padding(10.dp)
    ) {

        Column {
            // Header
            Header()
            Spacer(modifier = Modifier.height(10.dp))
            // Formulario
            /*Formulario()

            // Lista de Notas
             */
            UmaNota("Estudar Android")
            Spacer(modifier = Modifier.height(10.dp))
            UmaNota("Reclamar do Android")
            Spacer(modifier = Modifier.height(10.dp))
            UmaNota("Chorar um pouquinho")
            Spacer(modifier = Modifier.height(10.dp))
            UmaNota("Voltar para a aula feliz")
        }

    }
}

@Preview
@Composable
fun Header(){

    Card(
        colors = CardDefaults.cardColors(Color.Yellow),
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {

            Icon(
                Icons.Default.Person,
                "img perfil",
                modifier = Modifier.size(60.dp)
            )

            Column {
                Text(
                    text = "Nome da Pessoa",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Programador",
                    style = MaterialTheme.typography.bodySmall
                )
            }

        }
    }


}


// @Preview
@Composable
fun UmaNota(nota: String) {

    Card(
        colors = CardDefaults.cardColors(Color.LightGray),
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {

            Icon(
                Icons.Default.CheckCircle,
                "img perfil",
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = nota,
                style = MaterialTheme.typography.bodyMedium
            )

        }
    }


}
