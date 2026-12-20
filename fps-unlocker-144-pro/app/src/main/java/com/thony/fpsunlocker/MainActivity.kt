package com.thony.fpsunlocker

import android.os.Bundle
import android.view.Display
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val bg = Color(0xFF080B16)
private val panel = Color(0xFF121A2B)
private val cyan = Color(0xFF39D9FF)
private val violet = Color(0xFF9871FF)

class MainActivity : ComponentActivity() {
    private var availableModes: List<Display.Mode> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        availableModes = if (android.os.Build.VERSION.SDK_INT >= 23) {
            @Suppress("DEPRECATION")
            (getSystemService(WINDOW_SERVICE) as WindowManager).defaultDisplay.supportedModes
                .distinctBy { it.modeId }.sortedBy { it.refreshRate }
        } else emptyList()

        setContent {
            var selected by remember { mutableStateOf<Float?>(null) }
            val current = if (android.os.Build.VERSION.SDK_INT >= 23) {
                @Suppress("DEPRECATION")
                (getSystemService(WINDOW_SERVICE) as WindowManager).defaultDisplay.refreshRate
            } else 0f
            val rates = availableModes.map { it.refreshRate }.distinct().sorted()
            MaterialTheme {
                Surface(color = bg) {
                    Column(
                        Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF111B35), bg, Color(0xFF090B13)))).padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(54.dp).background(Brush.linearGradient(listOf(cyan, violet)), RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                                Text("144", color = bg, fontWeight = FontWeight.Black, fontSize = 19.sp)
                            }
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text("FPS UNLOCKER", color = Color.White, fontWeight = FontWeight.Black, fontSize = 21.sp)
                                Text("144 PRO  •  DISPLAY CONTROL", color = cyan, fontSize = 10.sp, letterSpacing = 1.5.sp)
                            }
                        }
                        Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(22.dp)) {
                            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("REFRESH RATE DETECTED", color = Color.LightGray, fontSize = 11.sp, letterSpacing = 1.3.sp)
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text(String.format("%.0f", current), color = Color.White, fontSize = 54.sp, fontWeight = FontWeight.Black)
                                    Text(" Hz", color = cyan, fontSize = 20.sp, modifier = Modifier.padding(bottom = 9.dp))
                                }
                                Text("Frecuencia informada por el sistema", color = Color.Gray, fontSize = 12.sp)
                            }
                        }
                        Text("MODOS DISPONIBLES", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        if (rates.isEmpty()) {
                            Text("No se pudieron consultar los modos de pantalla en este dispositivo.", color = Color.LightGray)
                        } else {
                            rates.forEach { hz ->
                                Row(
                                    Modifier.fillMaxWidth().border(1.dp, if (selected == hz) cyan else Color(0xFF29344A), RoundedCornerShape(14.dp))
                                        .background(panel, RoundedCornerShape(14.dp)).padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(Modifier.weight(1f)) {
                                        Text("${hz.toInt()} Hz", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                        Text(if (hz == current) "Modo actual" else "Modo admitido por la pantalla", color = Color.Gray, fontSize = 11.sp)
                                    }
                                    Button(onClick = {
                                        selected = hz
                                        val mode = availableModes.firstOrNull { it.refreshRate == hz }
                                        if (mode != null && android.os.Build.VERSION.SDK_INT >= 23) {
                                            val attrs = window.attributes
                                            attrs.preferredDisplayModeId = mode.modeId
                                            window.attributes = attrs
                                        }
                                    }, colors = ButtonDefaults.buttonColors(containerColor = if (selected == hz) violet else Color(0xFF23334D))) {
                                        Text(if (selected == hz) "SELECCIONADO" else "USAR", fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                        Spacer(Modifier.weight(1f))
                        Text("IMPORTANTE: solo aparecen frecuencias que el fabricante declara compatibles. Android o el fabricante pueden ignorar la solicitud. Esta app no convierte una pantalla de 60 Hz en 120/144 Hz ni elimina límites internos de los juegos.", color = Color(0xFF9BA8BE), fontSize = 11.sp, lineHeight = 16.sp)
                        Text("SIN ROOT  •  ANDROID 6.0+", color = cyan, fontSize = 10.sp, letterSpacing = 1.2.sp)
                    }
                }
            }
        }
    }
}