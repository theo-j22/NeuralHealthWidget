package com.example.neuralhealth

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.LocalSize
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.appWidgetBackground
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

class NeuralHealthWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = NeuralHealthWidget()
}

class NeuralHealthWidget : GlanceAppWidget() {
    
    // CRITICAL FIX 1: This tells Glance to recalculate when the user resizes the widget!
    override val sizeMode = SizeMode.Exact
    
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val manager = HealthConnectManager(context)
        val steps = manager.readDailySteps()

        provideContent {
            // CRITICAL FIX 2: Check how big the user stretched the widget
            val size = LocalSize.current
            
            // If the user drags it large, boost the font sizes massively!
            val isLarge = size.width > 160.dp && size.height > 160.dp
            val numberSize = if (isLarge) 68.sp else 42.sp
            val headerSize = if (isLarge) 18.sp else 12.sp
            val padding = if (isLarge) 24.dp else 16.dp

            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .appWidgetBackground() 
                    .background(ColorProvider(Color(0xFFF8FAFC)))
                    .padding(padding)
            ) {
                Column(
                    modifier = GlanceModifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "TODAY",
                        style = TextStyle(
                            fontSize = headerSize,
                            fontWeight = FontWeight.Bold,
                            color = ColorProvider(Color(0xFF1A73E8))
                        )
                    )
                    Spacer(modifier = GlanceModifier.height(8.dp))
                    
                    Text(
                        text = String.format("%,d", steps),
                        style = TextStyle(
                            fontSize = numberSize,
                            fontWeight = FontWeight.Bold,
                            color = ColorProvider(Color(0xFF1E1E1E))
                        )
                    )
                    
                    Spacer(modifier = GlanceModifier.height(4.dp))
                    Text(
                        text = "STEPS",
                        style = TextStyle(
                            fontSize = headerSize,
                            fontWeight = FontWeight.Medium,
                            color = ColorProvider(Color(0xFF757575))
                        )
                    )
                }
            }
        }
    }
}
