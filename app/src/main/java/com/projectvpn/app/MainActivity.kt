package com.projectvpn.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080D18)
private val Panel = Color(0xFF111C30)
private val Blue = Color(0xFF2878FF)
private val Cyan = Color(0xFF42D9FF)
private val Muted = Color(0xFF8C9BB5)

data class VPNServer(val country: String, val flag: String, val city: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ProjectVPN() }
    }
}

@Composable
fun ProjectVPN() {
    var connected by remember { mutableStateOf(false) }
    var selected by remember { mutableIntStateOf(0) }
    var english by remember { mutableStateOf(false) }

    val servers = listOf(
        VPNServer("Германия", "🇩🇪 ", "Frankfurt"),
        VPNServer("Нидерланды", "🇳🇱 ", "Amsterdam"),
        VPNServer("Польша", "🇵🇱 ", "Warsaw"),
        VPNServer("США", "🇺🇸 ", "New York"),
        VPNServer("Япония", "🇯🇵 ", "Tokyo")
    )

    val title = if (english) "Secure your connection" else "Защитите своё соединение"
    val status = if (connected) {
        if (english) "CONNECTED" else "ПОДКЛЮЧЕНО"
    } else {
        if (english) "NOT CONNECTED" else "НЕ ПОДКЛЮЧЕНО"
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("PROJECT", color = Color.White, fontSize = 23.sp,
                        fontWeight = FontWeight.Black, letterSpacing = 3.sp)
                    Text("VPN", color = Cyan, fontSize = 12.sp,
                        fontWeight = FontWeight.Bold, letterSpacing = 5.sp)
                }
                Text(
                    if (english) "RU / EN" else "RU / EN",
                    color = Cyan,
                    modifier = Modifier
                        .background(Panel, RoundedCornerShape(12.dp))
                        .clickable { english = !english }
                        .padding(12.dp)
                )
}

            Spacer(Modifier.height(42.dp))
            Text(title, color = Muted, fontSize = 15.sp)
            Spacer(Modifier.height(12.dp))
            Text(status, color = if (connected) Cyan else Color.White,
                fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)

            Spacer(Modifier.height(28.dp))

            Box(
                modifier = Modifier
                    .size(210.dp)
                    .background(Blue.copy(alpha = 0.10f), CircleShape)
                    .padding(14.dp)
                    .background(Blue.copy(alpha = 0.18f), CircleShape)
                    .padding(14.dp)
                    .background(Blue, CircleShape)
                    .clickable { connected = !connected },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "⏻",
                    color = Color.White,
                    fontSize = 76.sp,
                    fontWeight = FontWeight.Light
                )
            }

            Spacer(Modifier.height(18.dp))
            Text(
                if (connected) {
                    if (english) "Disconnect" else "Отключиться"
                } else {
                    if (english) "Tap to connect" else "Нажмите для подключения"
                },
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(34.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text(
                        if (english) "SELECT LOCATION" else "ВЫБЕРИТЕ СТРАНУ",
                        color = Muted, fontSize = 11.sp,
                        fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp
                    )
                    Spacer(Modifier.height(14.dp))
                    servers.forEachIndexed { index, server ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (!connected) selected = index
                                }
                                .padding(vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(server.flag, fontSize = 27.sp)
                            Spacer(Modifier.width(14.dp))
                            Column(Modifier.weight(1f)) {
                                Text(server.country, color = Color.White,
                                    fontWeight = FontWeight.SemiBold)
                                Text(server.city, color = Muted, fontSize = 12.sp)
                            }
                            if (selected == index) {
                                Text("✓", color = Cyan, fontSize = 20.sp)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(
                    if (english) "DOWNLOAD" else "СКОРОСТЬ",
                    if (connected) "— Mbps" else "0 Mbps",
                    Modifier.weight(1f)
                )
                StatCard(
                    "PING",
                    if (connected) "— ms" else "— ms",
                    Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(28.dp))
            Text(
                if (english) "Premium protection. Simple connection."
                else "Премиальная защита. Простое подключение.",
                color = Muted, fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(12.dp))
            Text("PROJECT VPN  •  v1.0", color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, color = Muted, fontSize = 10.sp)
            Spacer(Modifier.height(8.dp))
            Text(value, color = Cyan, fontSize = 17.sp,
                fontWeight = FontWeight.Bold)
        }
    }
}
