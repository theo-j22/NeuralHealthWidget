package com.example.neuralhealth

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class NeuralHealthWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = NeuralHealthWidget()
}

class NeuralHealthWidget : GlanceAppWidget() {
    
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val manager = HealthConnectManager(context)
        val steps = manager.readDailySteps()

        provideContent {
            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .appWidgetBackground() 
                    .background(ColorProvider(Color(0xFFF8FAFC)))
                    .padding(16.dp)
            ) {
                Column(
                    modifier = GlanceModifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "TODAY",
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = ColorProvider(Color(0xFF1A73E8))
                        )
                    )
                    Spacer(modifier = GlanceModifier.height(4.dp))
                    
                    Text(
                        text = String.format("%,d", steps),
                        style = TextStyle(
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Bold, // FIX: Glance only supports Bold
                            color = ColorProvider(Color(0xFF1E1E1E))
                        )
                    )
                    
                    Text(
                        text = "STEPS",
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = ColorProvider(Color(0xFF757575))
                        )
                    )
                }
            }
        }
    }
}
                    
                    Text(
                        text = "STEPS",
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = ColorProvider(Color(0xFF757575))
                        )
                    )
                }
            }
        }
    }
}
                    )
                    Spacer(modifier = GlanceModifier.height(8.dp))
                    
                    // Massive, editorial numbers standard in the Neural UI update
                    Text(
                        text = String.format("%,d", steps),
                        style = TextStyle(
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Bold,
                            color = ColorProvider(Color(0xFF1E1E1E))
                        )
                    )
                    
                    Spacer(modifier = GlanceModifier.height(2.dp))
                    Text(
                        text = "STEPS",
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = ColorProvider(Color(0xFF757575))
                        )
                    )
                }
            }
        }
    }
}
