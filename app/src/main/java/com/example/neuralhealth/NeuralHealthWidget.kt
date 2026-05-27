package com.example.neuralhealth

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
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
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

class NeuralHealthWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = NeuralHealthWidget()
}

class NeuralHealthWidget : GlanceAppWidget() {
    
    companion object {
        // We define the 3 exact breakpoints for the Android Launcher
        val SMALL_SQUARE = DpSize(100.dp, 100.dp)
        val HORIZONTAL_RECTANGLE = DpSize(250.dp, 100.dp)
        val BIG_SQUARE = DpSize(250.dp, 250.dp)
    }

    // CRITICAL FIX: Hand the launcher the 3 pre-built sizes so it snaps instantly
    override val sizeMode = SizeMode.Responsive(
        setOf(SMALL_SQUARE, HORIZONTAL_RECTANGLE, BIG_SQUARE)
    )
    
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val manager = HealthConnectManager(context)
        val steps = manager.readDailySteps()

        provideContent {
            val size = LocalSize.current
            
            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .appWidgetBackground() 
                    .background(ColorProvider(Color(0xFFF8FAFC)))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                // If the user drags it wide (like a search bar), switch to a Row layout!
                if (size.width >= HORIZONTAL_RECTANGLE.width && size.height < BIG_SQUARE.height) {
                    Row(
                        modifier = GlanceModifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "TODAY",
                            style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ColorProvider(Color(0xFF1A73E8)))
                        )
                        Spacer(modifier = GlanceModifier.width(16.dp))
                        Text(
                            text = String.format("%,d", steps),
                            style = TextStyle(fontSize = 48.sp, fontWeight = FontWeight.Bold, color = ColorProvider(Color(0xFF1E1E1E)))
                        )
                        Spacer(modifier = GlanceModifier.width(12.dp))
                        Text(
                            text = "STEPS",
                            style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium, color = ColorProvider(Color(0xFF757575)))
                        )
                    }
                } 
                // Otherwise, use the standard Column layout (scales up if BIG_SQUARE)
                else {
                    val isLarge = size.height >= BIG_SQUARE.height
                    
                    Column(
                        modifier = GlanceModifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "TODAY",
                            style = TextStyle(
                                fontSize = if (isLarge) 18.sp else 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = ColorProvider(Color(0xFF1A73E8))
                            )
                        )
                        Spacer(modifier = GlanceModifier.height(if (isLarge) 12.dp else 4.dp))
                        
                        Text(
                            text = String.format("%,d", steps),
                            style = TextStyle(
                                fontSize = if (isLarge) 64.sp else 36.sp, // Massive neural text for large widget
                                fontWeight = FontWeight.Bold,
                                color = ColorProvider(Color(0xFF1E1E1E))
                            )
                        )
                        
                        Spacer(modifier = GlanceModifier.height(if (isLarge) 8.dp else 2.dp))
                        Text(
                            text = "STEPS",
                            style = TextStyle(
                                fontSize = if (isLarge) 16.sp else 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = ColorProvider(Color(0xFF757575))
                            )
                        )
                    }
                }
            }
        }
    }
}
