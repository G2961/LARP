package ru.larp.desktop

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.skia.ColorAlphaType
import org.jetbrains.skia.ColorType
import org.jetbrains.skia.FilterTileMode
import org.jetbrains.skia.Font
import org.jetbrains.skia.FontMgr
import org.jetbrains.skia.FontStyle
import org.jetbrains.skia.Image
import org.jetbrains.skia.ImageInfo
import org.jetbrains.skia.Matrix33
import org.jetbrains.skia.Paint
import kotlin.math.floor
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToInt

private const val NOISE_W = 1200f
private const val NOISE_H = 320f
private const val CYCLE_MS = 60_000
private const val LOGO_TEXT = "LARP"
private const val TEX_W = 640
private const val TEX_H = 170

object NebulaCache {
    @Volatile
    var images: Pair<Image, Image>? = null
}

@Composable
fun LarpLogo(active: Boolean, modifier: Modifier = Modifier) {
    NebulaLogo(active = active, modifier = modifier)
}

@Composable
fun Eyebrow(active: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 14.dp),
    )
}

@Composable
fun NebulaLogo(active: Boolean, modifier: Modifier = Modifier) {
    var textures by remember { mutableStateOf(NebulaCache.images) }

    LaunchedEffect(Unit) {
        if (textures == null) {
            val built = withContext(Dispatchers.Default) {
                NebulaCache.images ?: runCatching {
                    buildNebulaImages(seed = 20261016L, width = TEX_W, height = TEX_H)
                }.getOrNull()
            }
            if (built != null) {
                NebulaCache.images = built
                textures = built
            }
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

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(3.75f),
    ) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas

        drawIntoCanvas { canvas ->
            val nc = canvas.nativeCanvas
            val tf = FontMgr.default.matchFamilyStyle("Segoe UI", FontStyle.BOLD)
                ?: FontMgr.default.matchFamilyStyle("sans-serif", FontStyle.BOLD)
            val font = Font(tf, h * 0.72f)
            val textPaint = Paint().apply {
                isAntiAlias = true
            }

            val pair = textures
            if (pair == null) {
                textPaint.color = 0xFF161616.toInt()
                val textWidth = font.measureTextWidth(LOGO_TEXT)
                val x = (w - textWidth) / 2f
                val baseline = h * 0.775f
                nc.drawString(LOGO_TEXT, x, baseline, font, textPaint)
                return@drawIntoCanvas
            }

            val stripOffset = -(phase * w)
            val img = if (active) pair.first else pair.second
            val scaleX = w / TEX_W.toFloat()
            val scaleY = h / TEX_H.toFloat()
            val matrix = Matrix33.makeScale(scaleX, scaleY)
                .makeConcat(Matrix33.makeTranslate(stripOffset, 0f))
            val shader = img.makeShader(FilterTileMode.REPEAT, FilterTileMode.CLAMP, matrix)
            textPaint.shader = shader
            textPaint.alpha = if (active) 255 else 115

            val textWidth = font.measureTextWidth(LOGO_TEXT)
            val x = (w - textWidth) / 2f
            val baseline = h * 0.775f
            nc.drawString(LOGO_TEXT, x, baseline, font, textPaint)
        }
    }
}

// --- Генерация периодичной небулы ---

private class Grid(val cols: Int, val rows: Int, val data: FloatArray)

private fun makeGrid(cols: Int, rows: Int, rnd: kotlin.random.Random): Grid =
    Grid(cols, rows, FloatArray(cols * rows) { rnd.nextFloat() })

private fun sampleGrid(g: Grid, x: Float, y: Float): Float {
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
    val ri = r.roundToInt().coerceIn(0, 255)
    val gi = g.roundToInt().coerceIn(0, 255)
    val bi = b.roundToInt().coerceIn(0, 255)
    return (0xFF shl 24) or (ri shl 16) or (gi shl 8) or bi
}

private fun buildNebulaImages(seed: Long, width: Int, height: Int): Pair<Image, Image> {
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

    val pixels = IntArray(width * height)
    val xScale = NOISE_W / width
    val yScale = NOISE_H / height

    for (py in 0 until height) {
        val y = py * yScale
        for (px in 0 until width) {
            val x = px * xScale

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
            var v = 0.06f + smoothstep(0.22f, 0.76f, warped) * 0.86f

            val warm = smoothstep(0.47f, 0.72f, eddyNoise + (a - 0.5f) * 0.28f)
            val warm2 = smoothstep(0.54f, 0.78f, c * 0.62f + fw * 0.38f + (b - 0.5f) * 0.22f)
            v += warm * 0.11f + warm2 * 0.055f

            val shadow = 1f - smoothstep(0.30f, 0.52f, warped)
            v -= shadow * 0.06f

            v += (d - 0.5f) * 0.018f + (g2 - 0.5f) * 0.012f
            v = v.coerceIn(0f, 1f)

            v = v.pow(0.78f)
            if (v > 0.78f) v = 0.78f + (v - 0.78f) * 0.70f
            if (v > 0.92f) v = 0.92f + (v - 0.92f) * 0.50f

            pixels[py * width + px] = colorFor(v)
        }
    }

    val info = ImageInfo(width, height, ColorType.RGBA_8888, ColorAlphaType.PREMUL)

    val colorBytes = ByteArray(width * height * 4)
    val grayBytes = ByteArray(width * height * 4)

    for (i in pixels.indices) {
        val p = pixels[i]
        val r = (p shr 16) and 0xFF
        val g = (p shr 8) and 0xFF
        val b = p and 0xFF
        val a = (p shr 24) and 0xFF

        val lum = (0.299f * r + 0.587f * g + 0.114f * b).roundToInt().coerceIn(0, 255)

        val idx = i * 4
        colorBytes[idx] = r.toByte()
        colorBytes[idx + 1] = g.toByte()
        colorBytes[idx + 2] = b.toByte()
        colorBytes[idx + 3] = a.toByte()

        grayBytes[idx] = lum.toByte()
        grayBytes[idx + 1] = lum.toByte()
        grayBytes[idx + 2] = lum.toByte()
        grayBytes[idx + 3] = a.toByte()
    }

    val colorImg = Image.makeRaster(info, colorBytes, width * 4)
    val grayImg = Image.makeRaster(info, grayBytes, width * 4)
    return colorImg to grayImg
}
