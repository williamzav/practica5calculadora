package com.example.practica05

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practica5.ui.theme.Practica5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Composable
fun PantallaCalculadora() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //El contenido irá aquí
        var num1 by remember { mutableStateOf("") }
        var num2 by remember { mutableStateOf("") }
        var resultado by remember { mutableStateOf("0") }

        OutlinedTextField(
            value = num1,
            onValueChange = { num1 = it },
            label = { Text("Primer número")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = num2,
            onValueChange = { num2 = it },
            label = { Text("Primer número")},
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val n1 = num1.toDoubleOrNull() ?:0.0
                val n2 = num2.toDoubleOrNull() ?:0.0
                resultado = (n1 + n2).toString()
            },
            modifier = Modifier.fillMaxWidth().padding(10.dp)
        ) {
            Text("Sumar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Resulrado: $resultado",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = {
                num1 = ""
                num2 = ""
                resultado = "0"
            },
            modifier = Modifier.padding(top = 10.dp)
        ) {
            Text("Limpiar")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewCalculadora() {
    PantallaCalculadora()
}