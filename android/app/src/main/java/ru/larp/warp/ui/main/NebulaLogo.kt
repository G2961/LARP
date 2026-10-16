package ru.larp.warp.ui.main

import android.graphics.Bitmap
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.Typeface
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawIntoCanvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.floor
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * Порт LogoView из официального клиента 1.1.1.1: внутри надписи-маски «LARP»
 * плывёт периодичная облачная текстура (fBm value noise + двухступенчатый
 * domain warp), цикл 60 секунд, linear, бесконечно.
 *
 * Текстура генерируется один раз в фоне: растр 640x170 в шумовом
 * пространстве 1200x320, периодичном по X — стык бесконечной ленты бесшовный.
 */
private const val NOISE_W = 1200f
private const val NOISE_H = 320f
private const val CYCLE_MS = 60_000
private const val LOGO_TEXT = "LARP"

@Composable
fun NebulaLogo(active: Boolean, modifier: Modifier = Modifier) {
    var nebula by remember { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(Unit) {
        nebula = withContext(Dispatchers.Default) {
            runCatching { buildNebulaBitmap(seed = 20261016L, width = 640, height = 170) }.getOrNull()
        }
    }
    val phase by rememberInfiniteTransition(label = "nebula").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = CYCLE_MS, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "phase",
    )

    val image = nebula?.asImageBitmap()
    val dimFilter = remember {
        ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(3.75f)
            .graphicsLayer {
                // Маска через DST_IN требует offscreen-слоя, иначе xfermode
                // зацепит фон экрана
                compositingStrategy = CompositingStrategy.Offscreen
            },
    ) {
        val w = size.width.roundToInt()
        val h = size.height.roundToInt()
        if (w == 0 || h == 0) return@Canvas

        // Тёмная подложка букв — видна до готовности текстуры
        drawLetterMask(w, h, fillColor = Color(0xFF161616))

        if (image != null) {
            val stripOffset = -(phase * w).roundToInt()
            val alpha = if (active) 1f else 0.45f
            val filter = if (active) null else dimFilter
            val src = IntSize(image.width, image.height)
            drawImage(
                image = image,
                srcOffset = Offset.Zero,
                srcSize = src,
                dstOffset = IntOffset(stripOffset, 0),
                dstSize = IntSize(w, h),
                alpha = alpha,
                colorFilter = filter,
                filterQuality = FilterQuality.Medium,
            )
            drawImage(
                image = image,
                srcOffset = Offset.Zero,
                srcSize = src,
                dstOffset = IntOffset(stripOffset + w, 0),
                dstSize = IntSize(w, h),
                alpha = alpha,
                colorFilter = filter,
                filterQuality = FilterQuality.Medium,
            )
            // Маска: остаётся только то, что под буквами
            drawLetterMask(w, h, fillColor = Color.White, dstIn = true)
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawLetterMask(
    width: Int,
    height: Int,
    fillColor: Color,
    dstIn: Boolean = false,
) {
    drawIntoCanvas { canvas ->
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            textSize = height * 0.672f
            letterSpacing = 0.019f
            color = android.graphics.Color.argb(
                (fillColor.alpha * 255).roundToInt(),
                (fillColor.red * 255).roundToInt(),
                (fillColor.green * 255).roundToInt(),
                (fillColor.blue * 255).roundToInt(),
            )
            if (dstIn) xfermode = PorterDuffXfermode(PorterDuff.Mode.DST_IN)
        }
        val textWidth = paint.measureText(LOGO_TEXT)
        val x = (width - textWidth) / 2f
        val baseline = height * 0.775f
        canvas.nativeCanvas.drawText(LOGO_TEXT, x, baseline, paint)
    }
}

// --- Генерация периодичной небулы (порт JS-алгоритма) ------------------------

private class Grid(val cols: Int, val rows: Int, val data: FloatArray)

private fun makeGrid(cols: Int, rows: Int, rnd: kotlin.random.Random): Grid =
    Grid(cols, rows, FloatArray(cols * rows) { rnd.nextFloat() })

private fun sampleGrid(g: Grid, x: Float, y: Float): Float {
    // Периодично по X (границы сеток делят NOISE_W нацело), clamp по Y
    val gx = (x / NOISE_W * g.cols).mod(g.cols.toFloat())
    val gy = (y / NOISE_H * (g.rows - 1)).coerceIn(0f, (g.rows - 1).toFloat())
    val x0 = floor(gx).toInt().mod(g.cols)
    val x1 = (x0 + 1).mod(g.cols)
    val y0 = floor(gy).toInt().coerceIn(0, g.rows - 2)
    val y1 = min(y0 + 1, g.rows - 1)
    val tx = gx - floor(gx)
    val ty = gy - y0
    val at = fun(xx: Int, yy: Int): Float = g.data[yy * g.cols + xx]
    val a = at(x0, y0) * (1 - tx) + at(x1, y0) * tx
    val b = at(x0, y1) * (1 - tx) + at(x1, y1) * tx
    return a * (1 - ty) + b * ty
}

private fun smoothstep(a: Float, b: Float, t: Float): Float {
    val v = ((t - a) / (b - a)).coerceIn(0f, 1f)
    return v * v * (3 - 2 * v)
}

private val PALETTE = floatArrayOf(0.00f, 0.30f, 0.50f, 0.65f, 0.78f, 0.88f, 0.95f, 1.00f)
private val PALETTE_COLORS = intArrayOf(
    0xFF5E0A08.toInt(), 0xFF8E1A12.toInt(), 0xFFC62820.toInt(), 0xFFE8402A.toInt(),
    0xFFFF6B35.toInt(), 0xFFFF8C42.toInt(), 0xFFFFC9A0.toInt(), 0xFFFFE9D6.toInt(),
)

private fun colorFor(v: Float): Int {
    val value = v.coerceIn(0f, 1f)
    var i = 1
    while (i < PALETTE.size - 1 && value > PALETTE[i]) i++
    val c0 = PALETTE_COLORS[i - 1]
    val c1 = PALETTE_COLORS[i]
    val span = PALETTE[i] - PALETTE[i - 1]
    val t = smoothstep(0f, 1f, (value - PALETTE[i - 1]) / span)
    fun ch(color: Int, shift: Int): Float = ((color shr shift) and 0xFF).toFloat()
    val r = ch(c0, 16) + (ch(c1, 16) - ch(c0, 16)) * t
    val g = ch(c0, 8) + (ch(c1, 8) - ch(c0, 8)) * t
    val b = ch(c0, 0) + (ch(c1, 0) - ch(c0, 0)) * t
    return android.graphics.Color.rgb(r.roundToInt(), g.roundToInt(), b.roundToInt())
}

private fun buildNebulaBitmap(seed: Long, width: Int, height: Int): Bitmap {
    val rnd = kotlin.random.Random(seed)
    val fields = mapOf(
        "macro" to makeGrid(15, 6, rnd),
        "mid" to makeGrid(30, 12, rnd),
        "detail" to makeGrid(60, 24, rnd),
        "micro" to makeGrid(120, 32, rnd),
        "warpX" to makeGrid(15, 8, rnd),
        "warpY" to makeGrid(30, 12, rnd),
        "warp2" to makeGrid(15, 6, rnd),
        "warp3" to makeGrid(30, 12, rnd),
    )
    fun f(name: String, x: Float, y: Float): Float = sampleGrid(fields.getValue(name), x, y)

    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val pixels = IntArray(width * height)
    val xScale = NOISE_W / width
    val yScale = NOISE_H / height

    for (py in 0 until height) {
        val y = py * yScale
        for (px in 0 until width) {
            val x = px * xScale

            // Периодичный двухступенчатый domain warp: границы облаков
            // закручиваются вместо горизонтальных полос
            val wx = f("warpX", x, y) - 0.5f
            val wy = f("warpY", x + 137f, y + 43f) - 0.5f
            val w2 = f("warp2", x + 311f, y + 121f) - 0.5f
            val w3 = f("warp3", x + 67f, y + 197f) - 0.5f
            val sx = x + wx * 142f + wy * 88f + w2 * 34f
            val sy = (y + wy * 64f + w2 * 43f + w3 * 22f).coerceIn(0f, NOISE_H - 1f)

            val a = f("macro", sx, sy)
            val b = f("mid", sx, sy)
            val c = f("detail", sx, sy)
            val d = f("micro", sx, sy)

            val e = f("mid", sx + 91f, sy + 57f)
            val fw = f("detail", sx + 173f, sy + 109f)
            val g2 = f("micro", sx + 37f, sy + 17f)

            val bodyNoise = a * 0.58f + b * 0.29f + c * 0.105f + d * 0.025f
            val eddyNoise = e * 0.55f + fw * 0.35f + g2 * 0.10f

            val warped = bodyNoise + (eddyNoise - 0.5f) * 0.22f
            var v = 0.04f + smoothstep(0.22f, 0.76f, warped) * 0.80f

            val warm = smoothstep(0.47f, 0.72f, eddyNoise + (a - 0.5f) * 0.28f)
            val warm2 = smoothstep(0.54f, 0.78f, c * 0.62f + fw * 0.38f + (b - 0.5f) * 0.22f)
            v += warm * 0.095f + warm2 * 0.045f

            val shadow = 1f - smoothstep(0.30f, 0.52f, warped)
            v -= shadow * 0.075f

            v += (d - 0.5f) * 0.018f + (g2 - 0.5f) * 0.012f
            v = v.coerceIn(0f, 1f)

            if (v > 0.75f) v = 0.75f + (v - 0.75f) * 0.62f
            if (v > 0.90f) v = 0.90f + (v - 0.90f) * 0.42f

            pixels[py * width + px] = colorFor(v)
        }
    }
    bitmap.setPixels(pixels, 0, width, 0, 0, width, height)
    return bitmap
}
