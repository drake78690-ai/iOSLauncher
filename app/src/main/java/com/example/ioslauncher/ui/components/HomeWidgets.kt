package com.example.ioslauncher.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeWidgetsRow(modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        WeatherWidgetCard(modifier = Modifier.weight(1f))
        CalendarWidgetCard(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun WeatherWidgetCard(modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(24.dp)
    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .height(148.dp)
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF1A4E8A), Color(0xFF4F93D6))
                )
            )
            .border(0.6.dp, Color.White.copy(alpha = 0.25f), shape)
            .padding(14.dp)
    ) {
        Column {
            Text("Kolkata", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text("24°", color = Color.White, fontSize = 38.sp, fontWeight = FontWeight.Light)
        }
        Column {
            Text("Mostly Clear", color = Color.White.copy(alpha = 0.92f), fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Text("H:27°  L:16°", color = Color.White.copy(alpha = 0.8f), fontSize = 11.sp)
        }
    }
}

@Composable
private fun CalendarWidgetCard(modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(24.dp)
    val now = remember { Date() }
    val dayOfWeek = remember(now) { SimpleDateFormat("EEEE", Locale.getDefault()).format(now).uppercase() }
    val dayOfMonth = remember(now) { SimpleDateFormat("d", Locale.getDefault()).format(now) }

    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .height(148.dp)
            .clip(shape)
            .background(Color(0xE6FFFFFF))
            .border(0.6.dp, Color.White.copy(alpha = 0.4f), shape)
            .padding(14.dp)
    ) {
        Column {
            Text(dayOfWeek, color = Color(0xFFFF3B30), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(dayOfMonth, color = Color(0xFF1C1C1E), fontSize = 36.sp, fontWeight = FontWeight.Light)
        }
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0x18007AFF))
                .padding(horizontal = 8.dp, vertical = 5.dp)
        ) {
            Text(
                text = "No more events today",
                color = Color(0xFF3A3A3C),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
