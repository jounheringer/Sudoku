package com.reringuy.sudokukmp.componentns

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun SudokuLogo() {
    val numberOneText = rememberTextMeasurer()
    val numberTwoText = rememberTextMeasurer()
    val numberSixText = rememberTextMeasurer()
    val numberEightText = rememberTextMeasurer()

    val commonStyle = TextStyle(fontSize = 40.sp)
    Canvas(
        modifier = Modifier.size(210.dp)
    ) {
        drawLine(
            strokeWidth = 5f,
            brush = Brush.verticalGradient(colors = listOf(Color.Black, Color.Black)),
            start = Offset(size.width / 3, 0f),
            end = Offset(size.width / 3, size.height),
            cap = StrokeCap.Round
        )
        drawLine(
            strokeWidth = 5f,
            brush = Brush.verticalGradient(colors = listOf(Color.Black, Color.Black)),
            start = Offset((size.width / 1.5).toFloat(), 0f),
            end = Offset((size.width / 1.5).toFloat(), size.height),
            cap = StrokeCap.Round
        )

        drawLine(
            strokeWidth = 5f,
            brush = Brush.verticalGradient(colors = listOf(Color.Black, Color.Black)),
            start = Offset(0f, size.width / 3),
            end = Offset(size.height, size.width / 3),
            cap = StrokeCap.Round
        )
        drawLine(
            strokeWidth = 5f,
            brush = Brush.verticalGradient(colors = listOf(Color.Black, Color.Black)),
            start = Offset(0f, (size.width / 1.5).toFloat()),
            end = Offset(size.height, (size.width / 1.5).toFloat()),
            cap = StrokeCap.Round
        )

        drawText(
            textMeasurer = numberOneText,
            text = "1",
            style = commonStyle,
            topLeft = Offset((size.width / 2) - 30, 40f)
        )
        drawText(
            textMeasurer = numberSixText,
            text = "6",
            style = commonStyle,
            topLeft = Offset((size.width / 1.3).toFloat(),  40f)
        )
        drawText(
            textMeasurer = numberTwoText,
            text = "2",
            style = commonStyle,
            topLeft = Offset(60f, (size.height / 2) - 60)
        )
        drawText(
            textMeasurer = numberEightText,
            text = "8",
            style = commonStyle,
            topLeft = Offset((size.width / 1.3).toFloat(),  (size.height / 2) - 60)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SudokuLogoPreview() {
    SudokuLogo()
}