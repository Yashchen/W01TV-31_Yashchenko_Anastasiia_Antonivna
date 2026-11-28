package ua.kpi.powerquality.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ua.kpi.powerquality.core.PowerQualityAnalyzer
import ua.kpi.powerquality.core.QualityStatus

/** Головний екран моніторингу, побудований на Column, Row, Card і Canvas. */
@Composable
fun DashboardScreen(onSignOut: () -> Unit) {
    var sample by remember { mutableStateOf(PowerQualityAnalyzer.generateDemoSample()) }
    val thdHistory = remember { mutableStateListOf(2.8f, 3.1f, 2.6f, 3.4f, 2.9f, 3.2f, 2.7f, 3.0f) }
    val status = PowerQualityAnalyzer.evaluate(sample)

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background).padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("POWER QUALITY", color = MaterialTheme.colorScheme.primary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("Моніторинг мережі", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            TextButton(onClick = onSignOut) { Text("Вийти") }
        }
        Spacer(Modifier.height(8.dp))
        Text("Варіант 20 • Система контролю якості електроенергії", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
        Spacer(Modifier.height(18.dp))

        StatusCard(status = status)
        Spacer(Modifier.height(16.dp))
        Text("Основні показники", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            MetricCard("Напруга", "${sample.voltage.format(1)}", "В", "Номінал 230 В", Modifier.weight(1f))
            MetricCard("Частота", "${sample.frequency.format(2)}", "Гц", "Номінал 50 Гц", Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            MetricCard("THD", "${sample.thd.format(2)}", "%", "Гармонічні спотворення", Modifier.weight(1f))
            MetricCard("cos φ", "${sample.powerFactor.format(2)}", "", "Коефіцієнт потужності", Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            MetricCard("Струм", "${sample.current.format(2)}", "А", "Діюче значення", Modifier.weight(1f))
            MetricCard("Активна потужність", "${sample.activePower.format(0)}", "Вт", "P = U × I × cos φ", Modifier.weight(1f))
        }
        Spacer(Modifier.height(18.dp))
        Text("Динаміка THD", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(Modifier.fillMaxWidth().padding(16.dp)) {
                Text("Останні демонстраційні вимірювання", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                Spacer(Modifier.height(10.dp))
                ThdChart(thdHistory.toList())
                Spacer(Modifier.height(8.dp))
                Text("Значення оновлюються локальним генератором даних.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                sample = PowerQualityAnalyzer.generateDemoSample()
                thdHistory.add(sample.thd.toFloat())
                if (thdHistory.size > 12) thdHistory.removeAt(0)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Оновити показники", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(12.dp))
        Text(
            "Примітка: це навчальна симуляція. Показники та пороги призначені лише для демонстрації логіки застосунку й не є вимірюваннями реальної мережі або висновком про відповідність стандартам.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 11.sp
        )
        Spacer(Modifier.height(22.dp))
    }
}

/** Картка підсумкового стану якості електроенергії. */
@Composable
private fun StatusCard(status: QualityStatus) {
    val color = when (status) {
        QualityStatus.GOOD -> MaterialTheme.colorScheme.primary
        QualityStatus.WARNING -> androidx.compose.ui.graphics.Color(0xFFFFC66D)
        QualityStatus.CRITICAL -> MaterialTheme.colorScheme.error
    }
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Canvas(Modifier.size(14.dp)) { drawCircle(color = color) }
            Spacer(Modifier.size(12.dp))
            Column {
                Text("Стан системи: ${status.title}", fontWeight = FontWeight.Bold, color = color)
                Text(status.description, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

/** Повторно використовувана картка числового параметра. */
@Composable
private fun MetricCard(title: String, value: String, unit: String, caption: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.fillMaxWidth().padding(14.dp)) {
            Text(title, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(value, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                if (unit.isNotBlank()) {
                    Text(" $unit", color = MaterialTheme.colorScheme.primary, fontSize = 12.sp, modifier = Modifier.padding(bottom = 3.dp))
                }
            }
            Spacer(Modifier.height(5.dp))
            Text(caption, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp)
        }
    }
}

/** Проста графічна візуалізація історії THD за допомогою Canvas. */
@Composable
private fun ThdChart(values: List<Float>) {
    val lineColor = MaterialTheme.colorScheme.primary
    val guideColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.25f)
    Canvas(modifier = Modifier.fillMaxWidth().height(128.dp)) {
        val left = 8.dp.toPx()
        val right = size.width - 8.dp.toPx()
        val top = 8.dp.toPx()
        val bottom = size.height - 8.dp.toPx()
        repeat(3) { index ->
            val y = top + (bottom - top) * index / 2f
            drawLine(guideColor, Offset(left, y), Offset(right, y), strokeWidth = 1.dp.toPx())
        }
        if (values.size > 1) {
            val minValue = 0f
            val maxValue = maxOf(8f, values.maxOrNull() ?: 8f)
            val points = values.mapIndexed { index, value ->
                val x = left + (right - left) * index / (values.size - 1).toFloat()
                val y = bottom - (value - minValue) / (maxValue - minValue) * (bottom - top)
                Offset(x, y)
            }
            val path = Path().apply {
                moveTo(points.first().x, points.first().y)
                points.drop(1).forEach { lineTo(it.x, it.y) }
            }
            drawPath(path, color = lineColor, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
            points.forEach { drawCircle(color = lineColor, radius = 4.dp.toPx(), center = it) }
        }
    }
}

private fun Double.format(digits: Int): String = "% .${digits}f".format(this).trim()
