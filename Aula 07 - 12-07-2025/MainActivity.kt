package com.empresa.androidecoville

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.empresa.androidecoville.ui.theme.AndroidEcovilleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidEcovilleTheme {
                primeiraTela()
                /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }*/
            }
        }
    }
}


// @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true)
@Composable
fun primeiraTela(){

    Scaffold {
        innerPadding ->
        Surface(
            color=Color.Blue,
            modifier = Modifier
                // .fillMaxSize()
                .padding(innerPadding)
                .width(200.dp)
                .height(200.dp),
            border = BorderStroke(5.dp, Color.LightGray),
            tonalElevation = 5.dp,
            shadowElevation = 5.dp
        ) {
            Text(
                text = "Ola Mundo!",
                style = MaterialTheme.typography.titleLarge
            )
        }
    }

}