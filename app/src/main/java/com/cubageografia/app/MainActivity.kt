package com.cubageografia.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF263563)
private val Teal = Color(0xFF2EAFA5)
private val Paper = Color(0xFFF5F7FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CubaGeografiaApp() }
    }
}

@Composable
fun CubaGeografiaApp() {
    var screen by remember { mutableStateOf("home") }
    var selectedMode by remember { mutableStateOf("provincias") }
    MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Teal, background = Paper)) {
        Surface(Modifier.fillMaxSize(), color = Paper) {
            when (screen) {
                "home" -> HomeScreen(
                    onMap = { screen = "map" },
                    onPlay = { screen = "modes" }
                )
                "modes" -> ModeScreen(
                    onBack = { screen = "home" },
                    onChoose = { selectedMode = it; screen = "game" }
                )
                "map" -> MapScreen(onBack = { screen = "home" })
                else -> GameScreen(mode = selectedMode, onBack = { screen = "modes" })
            }
        }
    }
}

@Composable
private fun HomeScreen(onMap: () -> Unit, onPlay: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text("CUBA", color = Teal, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
        Spacer(Modifier.height(8.dp))
        Text("Geografía", color = Navy, fontSize = 38.sp, fontWeight = FontWeight.Bold)
        Text("Conoce cada rincón de la isla.", color = Color(0xFF65708A), fontSize = 16.sp)
        Spacer(Modifier.height(42.dp))
        HomeAction("Abrir mapa", "Explora provincias y municipios", onMap)
        Spacer(Modifier.height(14.dp))
        HomeAction("Jugar", "Pon a prueba lo que sabes", onPlay, true)
    }
}

@Composable
private fun HomeAction(title: String, subtitle: String, action: () -> Unit, primary: Boolean = false) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable(onClick = action),
        shape = RoundedCornerShape(20.dp),
        color = if (primary) Navy else Color.White,
        shadowElevation = 2.dp
    ) {
        Column(Modifier.padding(22.dp)) {
            Text(title, color = if (primary) Color.White else Navy, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = if (primary) Color(0xFFD8E0F5) else Color(0xFF77819A), fontSize = 13.sp)
        }
    }
}

@Composable
private fun ModeScreen(onBack: () -> Unit, onChoose: (String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text("←  Volver", color = Navy, modifier = Modifier.clickable { onBack() })
        Spacer(Modifier.height(32.dp))
        Text("¿Qué quieres practicar?", color = Navy, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        HomeAction("Provincias", "Encuentra en el mapa la provincia indicada") { onChoose("provincias") }
        Spacer(Modifier.height(14.dp))
        HomeAction("Municipios", "Identifica a qué provincia pertenece cada municipio") { onChoose("municipios") }
    }
}

@Composable
private fun MapScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("←  Inicio", color = Navy, modifier = Modifier.clickable { onBack() })
        Spacer(Modifier.height(20.dp))
        Text("Mapa político", color = Navy, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("El mapa geográfico interactivo se incorporará con los límites administrativos verificados.", color = Color(0xFF65708A))
        Spacer(Modifier.height(20.dp))
        Box(Modifier.fillMaxWidth().weight(1f).background(Color.White, RoundedCornerShape(20.dp)), contentAlignment = Alignment.Center) {
            Text("Mapa de Cuba", color = Navy, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun GameScreen(mode: String, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text("←  Volver", color = Navy, modifier = Modifier.clickable { onBack() })
        Spacer(Modifier.height(32.dp))
        Text(if (mode == "provincias") "Reto de provincias" else "Reto de municipios", color = Navy, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text("La dinámica de preguntas y respuestas se activará junto con el mapa administrativo.", color = Color(0xFF65708A))
    }
}
