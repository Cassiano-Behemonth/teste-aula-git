package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "tela1"){
        composable("tela1"){
            Tela1(navController)
        }
        composable("tela2/{nome}"){
            val no = it.arguments?.getString("nome") ?: "sem nome"
            Tela2(no, navController)
        }
    }
}

@Composable
fun Tela1(navController: NavHostController) {

    val nome = "Marcos"

    Button(onClick = {
        navController.navigate("tela2/$nome")
    }){
        Text(text = "Abir Tela 02")
    }
}

@Composable
fun Tela2(nome: String, navController: NavHostController) {

    Text(text = "Ola $nome!")

    Button(onClick = {
        navController.popBackStack()
    }) {
        Text(text = "Voltar para tela 01")
    }
}

@Composable
fun Tela3(onClickAvancar: () -> Unit) {

    Button(onClick = onClickAvancar){
        Text(text = "Abir Tela 02")
    }
}