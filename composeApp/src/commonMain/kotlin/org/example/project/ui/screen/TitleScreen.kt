package org.example.project.ui.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * アプリ起動時に表示するタイトル画面。
 * ピカチュウのイラスト（Compose Canvasで描画）とアプリ名を見せ、
 * 「スタート」ボタンを押すとメイン画面（カード一覧）へ遷移する。
 */
@Composable
fun TitleScreen(onStart: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF3B0),
                        Color(0xFFFFD93B)
                    )
                )
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "ポケモンカードずかん",
            color = Color(0xFF2A4B8D),
            fontSize = 34.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Pokémon Card App",
            color = Color(0xFF3B5BA5),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(40.dp))

        // ピカチュウのイラスト
        Canvas(modifier = Modifier.size(220.dp)) {
            drawPikachu()
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onStart,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE3350D),
                contentColor = Color.White
            ),
            modifier = Modifier.size(width = 220.dp, height = 64.dp)
        ) {
            Text(
                text = "スタート",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * 基本図形でピカチュウ風の顔を描画する。
 * 描画領域（size）の正方形を前提に相対座標で配置する。
 */
private fun DrawScope.drawPikachu() {
    val w = size.width
    val h = size.height
    val yellow = Color(0xFFFFD93B)
    val outline = Color(0xFF3A2A00)
    val black = Color(0xFF2A2A2A)
    val red = Color(0xFFE3350D)

    val cx = w * 0.5f
    val cy = h * 0.58f
    val faceR = w * 0.32f

    // --- 耳（左右）。先端が黒い長い耳 ---
    fun drawEar(tipX: Float, baseX: Float) {
        // 耳本体（黄色）
        val ear = Path().apply {
            moveTo(baseX - w * 0.05f, cy - faceR * 0.7f)
            lineTo(tipX, h * 0.05f)
            lineTo(baseX + w * 0.05f, cy - faceR * 0.55f)
            close()
        }
        drawPath(ear, color = yellow)
        drawPath(ear, color = outline, style = androidx.compose.ui.graphics.drawscope.Stroke(width = w * 0.012f))
        // 先端の黒い部分
        val tip = Path().apply {
            moveTo(tipX - w * 0.045f, h * 0.105f)
            lineTo(tipX, h * 0.05f)
            lineTo(tipX + w * 0.045f, h * 0.105f)
            close()
        }
        drawPath(tip, color = black)
    }
    drawEar(tipX = w * 0.28f, baseX = cx - faceR * 0.55f)
    drawEar(tipX = w * 0.72f, baseX = cx + faceR * 0.55f)

    // --- 顔（黄色い円） ---
    drawCircle(color = yellow, radius = faceR, center = Offset(cx, cy))
    drawCircle(
        color = outline,
        radius = faceR,
        center = Offset(cx, cy),
        style = androidx.compose.ui.graphics.drawscope.Stroke(width = w * 0.012f)
    )

    // --- ほっぺ（赤い円） ---
    val cheekR = faceR * 0.28f
    drawCircle(color = red, radius = cheekR, center = Offset(cx - faceR * 0.62f, cy + faceR * 0.25f))
    drawCircle(color = red, radius = cheekR, center = Offset(cx + faceR * 0.62f, cy + faceR * 0.25f))

    // --- 目（黒い円＋白いハイライト） ---
    val eyeR = faceR * 0.18f
    val eyeY = cy - faceR * 0.15f
    val eyeDx = faceR * 0.42f
    listOf(cx - eyeDx, cx + eyeDx).forEach { ex ->
        drawCircle(color = black, radius = eyeR, center = Offset(ex, eyeY))
        drawCircle(color = Color.White, radius = eyeR * 0.35f, center = Offset(ex - eyeR * 0.25f, eyeY - eyeR * 0.3f))
    }

    // --- 鼻 ---
    drawCircle(color = black, radius = faceR * 0.05f, center = Offset(cx, cy + faceR * 0.02f))

    // --- 口（笑った口）---
    val mouth = Path().apply {
        moveTo(cx - faceR * 0.22f, cy + faceR * 0.18f)
        quadraticBezierTo(cx, cy + faceR * 0.5f, cx + faceR * 0.22f, cy + faceR * 0.18f)
    }
    drawPath(
        mouth,
        color = black,
        style = androidx.compose.ui.graphics.drawscope.Stroke(width = w * 0.012f)
    )
}
