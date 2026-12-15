package com.vacation.tripinmind.util

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun RoundedCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Canvas(
        modifier = Modifier
            .size(16.dp)
            .clickable { onCheckedChange(!checked) }
    ) {
        val radius = 6.dp.toPx()

        drawRoundRect(
            color = if (checked)
                Color(0xFF1976D2)
            else
                Color.Transparent,
            cornerRadius = CornerRadius(radius)
        )

        if (!checked) {
            drawRoundRect(
                color = Color(0xFF1976D2),
                style = Stroke(1.5.dp.toPx()),
                cornerRadius = CornerRadius(radius)
            )
        } else {
            drawLine(
                Color.White,
                Offset(size.width * 0.25f, size.height * 0.52f),
                Offset(size.width * 0.43f, size.height * 0.70f),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )
            drawLine(
                Color.White,
                Offset(size.width * 0.43f, size.height * 0.70f),
                Offset(size.width * 0.76f, size.height * 0.32f),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoundedCheckboxCheckedPreview() {
    MaterialTheme {
        RoundedCheckbox(checked = true, onCheckedChange = {})
    }
}

@Preview(showBackground = true)
@Composable
fun RoundedCheckboxPreview() {
    MaterialTheme {
        RoundedCheckbox(checked = false, onCheckedChange = {})
    }
}