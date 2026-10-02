package com.example.practica_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practica_1.ui.theme.Practica1Theme

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Practica1Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {

                        TarjetaPerfil()

                        EjemploRowCenter()

                        ComparacionArrangement()
                    }
                }
            }
        }
    }
}

@Composable
fun TarjetaPerfil(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Nombre del usuario")
        Text(text = "Subtítulo o cargo")
        Text(
            text = "Breve descripción de ejemplo para la tarjeta de perfil."
        )
    }
}


// Tarjeta de perfil horizontal
@Composable
fun EjemploRowCenter(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(24.dp),

        verticalAlignment = Alignment.CenterVertically,

        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Avatar")

        Column {
            Text(text = "Nombre del usuario")
            Text(text = "Subtítulo o cargo")
            Text(text = "Descripción breve del perfil.")
        }
    }
}


@Composable
fun ComparacionArrangement() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Text(text = "Arrangement.Center")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(Color(0xFFE0F2F1)),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Elemento 1")
            Text(text = "Elemento 2")
            Text(text = "Elemento 3")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Arrangement.spacedBy(20.dp)")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(Color(0xFFFFF3E0)),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(text = "Elemento 1")
            Text(text = "Elemento 2")
            Text(text = "Elemento 3")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Practica1Theme {
        Column {
            TarjetaPerfil()
            EjemploRowCenter()
            ComparacionArrangement()
        }
    }
}