package com.dicksam

import android.app.Activity
import android.content.pm.PackageManager
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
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
                DickSamHome(this)
            }
        }
    }
}

@Composable
private fun DickSamHome(activity: Activity) {
    var refresh by remember { mutableIntStateOf(0) }
    val usbManager = remember { activity.getSystemService(UsbManager::class.java) }
    val usbDevices = remember(refresh) {
        usbManager.deviceList.values.sortedBy { it.deviceName }
    }
    val hasUsbHost = remember {
        activity.packageManager.hasSystemFeature(PackageManager.FEATURE_USB_HOST)
    }

    val manufacturer = Build.MANUFACTURER.orEmpty().replaceFirstChar { it.uppercase() }
    val model = Build.MODEL.orEmpty()
    val brand = Build.BRAND.orEmpty()
    val androidVersion = Build.VERSION.RELEASE.orEmpty()
    val sdk = Build.VERSION.SDK_INT.toString()
    val patch = Build.VERSION.SECURITY_PATCH.orEmpty()
    val buildNumber = Build.DISPLAY.orEmpty()

    Surface(Modifier.fillMaxSize(), color = Ink) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("DICK SAM", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Paper)
                    Text("SAMSUNG DEVICE SERVICE", fontSize = 10.sp, letterSpacing = 2.sp, color = Muted)
                }
                Text("DS / 01", color = Accent, fontWeight = FontWeight.SemiBold)
            }
            HorizontalDivider(color = Color(0xFF41464A))

            SectionLabel("DEVICE OVERVIEW")
            InfoPanel("Detected device", listOf(manufacturer, model).filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Not reported" })
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.weight(1f)) { InfoPanel("Brand", brand.ifBlank { "Not reported" }) }
                Box(Modifier.weight(1f)) { InfoPanel("Android", androidVersion.ifBlank { "Not reported" }) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.weight(1f)) { InfoPanel("API level", sdk) }
                Box(Modifier.weight(1f)) { InfoPanel("USB devices", usbDevices.size.toString()) }
            }
            InfoPanel("Security patch", patch.ifBlank { "Not reported by Android" })
            InfoPanel("Build", buildNumber.ifBlank { "Not reported" })

            SectionLabel("KNOX GUARD")
            Column(
                Modifier.fillMaxWidth().background(Panel).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("STATUS", color = Muted, fontSize = 10.sp, letterSpacing = 1.4.sp)
                    Spacer(Modifier.weight(1f))
                    Text("NOT VERIFIED", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Text("No verified KG status source is connected", color = Paper, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    "DICK SAM will only show LOCKED or ACTIVE when a supported service returns a verifiable result. No operation is reported as successful without confirmation.",
                    color = Muted, fontSize = 13.sp, lineHeight = 19.sp
                )
            }

            SectionLabel("USB CONNECTION")
            InfoPanel("USB host support", if (hasUsbHost) "Available on this device" else "Not supported by this device")
            if (usbDevices.isEmpty()) {
                InfoPanel("Connected USB devices", "No USB device detected")
            } else {
                usbDevices.forEach { device -> UsbDevicePanel(device) }
            }

            Button(
                onClick = { refresh++ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Ink)
            ) {
                Text("REFRESH DEVICE SCAN", fontWeight = FontWeight.Bold)
            }

            Text(
                "Read-only device diagnostics • No sample devices • No simulated KG results",
                color = Muted, fontSize = 11.sp, lineHeight = 16.sp
            )
        }
    }
}

@Composable
private fun UsbDevicePanel(device: UsbDevice) {
    Column(
        Modifier.fillMaxWidth().background(Panel).padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(device.deviceName, color = Paper, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        Text(
            "Vendor ID: ${device.vendorId}  •  Product ID: ${device.productId}",
            color = Muted, fontSize = 12.sp
        )
        Text(
            "Interfaces: ${device.interfaceCount}  •  Device class: ${device.deviceClass}",
            color = Muted, fontSize = 12.sp
        )
    }
}

@Composable
private fun SectionLabel(value: String) {
    Text(value, color = Muted, fontSize = 11.sp, letterSpacing = 1.6.sp)
}

@Composable
private fun InfoPanel(label: String, value: String) {
    Column(
        Modifier.fillMaxWidth().background(Panel).padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        Text(label.uppercase(), color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
        Text(value.ifBlank { "Not available" }, color = Paper, fontSize = 15.sp, fontWeight = FontWeight.Medium)
    }
}
