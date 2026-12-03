package com.dicksam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF17191B)
private val Panel = Color(0xFF232629)
private val Muted = Color(0xFF9CA3A8)
private val Paper = Color(0xFFF1F0EC)
private val Accent = Color(0xFFB6B0A4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Ink,
                    surface = Panel,
                    primary = Accent,
                    onPrimary = Ink,
                    onBackground = Paper,
                    onSurface = Paper
                )
            ) {
                KgStatusScreen()
            }
        }
    }
}

@Composable
private fun KgStatusScreen() {
    var executionMessage by remember { mutableStateOf("No execution request has been sent.") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Ink
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "DICK SAM",
                color = Paper,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "KNOX GUARD",
                color = Muted,
                fontSize = 11.sp,
                letterSpacing = 2.2.sp
            )
            Spacer(Modifier.height(34.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Panel)
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "KG STATUS",
                    color = Muted,
                    fontSize = 11.sp,
                    letterSpacing = 1.8.sp
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "NOT VERIFIED",
                    color = Accent,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(14.dp))
                Text(
                    text = "A verified LOCKED or ACTIVE result requires a supported Samsung-authorized KG status service.",
                    color = Muted,
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                )
                Spacer(Modifier.height(24.dp))
                Button(
                    onClick = {
                        executionMessage =
                            "NOT SENT: Samsung-authorized KG service is not configured. No device state was changed."
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Accent,
                        contentColor = Ink
                    )
                ) {
                    Text(
                        text = "START EXECUTION",
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    text = executionMessage,
                    color = Muted,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}
