package com.example.neuralhealth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.PermissionController
import androidx.health.connect.client.permission.HealthPermission
import androidx.health.connect.client.records.StepsRecord

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // This removes the black bars at the top and bottom!
        enableEdgeToEdge()
        
        val isAvailable = HealthConnectClient.getSdkStatus(this) == HealthConnectClient.SDK_AVAILABLE
        
        setContent {
            if (!isAvailable) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Health Connect is not available on this device.")
                }
                return@setContent
            }

            val healthConnectClient = remember { HealthConnectClient.getOrCreate(this) }
            val permissions = remember { setOf(HealthPermission.getReadPermission(StepsRecord::class)) }
            var isGranted by remember { mutableStateOf(false) }

            val requestPermissionLauncher = rememberLauncherForActivityResult(
                PermissionController.createRequestPermissionResultContract()
            ) { grantedPermissions ->
                isGranted = grantedPermissions.containsAll(permissions)
            }

            LaunchedEffect(Unit) {
                val granted = healthConnectClient.permissionController.getGrantedPermissions()
                isGranted = granted.containsAll(permissions)
            }

            NeuralExpressiveUI(
                isGranted = isGranted,
                onRequestPermissions = { requestPermissionLauncher.launch(permissions) }
            )
        }
    }
}

@Composable
fun NeuralExpressiveUI(isGranted: Boolean, onRequestPermissions: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "neural_pulse")
    val color1 by infiniteTransition.animateColor(
        initialValue = Color(0xFFE3F2FD), 
        targetValue = Color(0xFFF3E5F5), 
        animationSpec = infiniteRepeatable(tween(4000, easing = LinearEasing), RepeatMode.Reverse),
        label = "color1"
    )
    val color2 by infiniteTransition.animateColor(
        initialValue = Color(0xFFF3E5F5),
        targetValue = Color(0xFFFFF3E0), 
        animationSpec = infiniteRepeatable(tween(5000, easing = LinearEasing), RepeatMode.Reverse),
        label = "color2"
    )

    // The gradient fills the entire screen (behind the status bar)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind { drawRect(Brush.linearGradient(listOf(color1, color2))) }
    ) {
        // systemBarsPadding() keeps the text safe from the camera notch and swipe bar
        Column(modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(28.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = if (isGranted) "Sync\nActive" else "Health\nAccess",
                fontSize = 64.sp, 
                fontWeight = FontWeight.Black, // Allowed here in standard Jetpack Compose
                lineHeight = 60.sp,
                letterSpacing = (-2).sp,
                color = Color(0xFF1E1E1E)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color.White.copy(alpha = 0.6f)) // Frosted glass effect
                    .padding(32.dp)
            ) {
                Text(
                    text = "The Neural Health widget requires access to your daily steps via Health Connect to display dynamic updates on your home screen.",
                    fontSize = 20.sp,
                    color = Color(0xFF454545),
                    lineHeight = 28.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onRequestPermissions,
                enabled = !isGranted,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .clip(CircleShape),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1A73E8),
                    disabledContainerColor = Color(0xFF0F9D58)
                )
            ) {
                Text(
                    text = if (isGranted) "Access Granted" else "Authorize Sync", 
                    fontSize = 20.sp, 
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
