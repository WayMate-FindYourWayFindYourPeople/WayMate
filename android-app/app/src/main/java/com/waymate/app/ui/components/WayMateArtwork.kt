package com.waymate.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.BronzeAccent
import com.waymate.app.ui.theme.MutedSandSurface
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.ObsidianPrimary
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.SoftSandSurface
import com.waymate.app.ui.theme.WarmBeigeSurface
import com.waymate.app.ui.theme.WarmCreamBackground
import com.waymate.app.ui.theme.WarmLinenContainer
import com.waymate.app.ui.theme.WarmStoneSurface
import com.waymate.app.ui.theme.WarmUmberSecondary

/**
 * Full-bleed subtle geometric route and radar-arc backdrop for the Welcome screen.
 */
@Composable
fun WelcomeJourneyBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    WarmBeigeSurface,
                    WarmCreamBackground,
                    WarmCreamBackground
                ),
                startY = 0f,
                endY = h
            )
        )

        // Concentric route arcs in the upper canvas
        val hubCenter = Offset(w * 0.5f, h * 0.24f)
        val radii = listOf(w * 0.22f, w * 0.38f, w * 0.56f, w * 0.76f)
        radii.forEachIndexed { idx, radius ->
            drawCircle(
                color = if (idx % 2 == 0) WarmLinenContainer.copy(alpha = 0.7f) else MutedSandSurface.copy(alpha = 0.65f),
                radius = radius,
                center = hubCenter,
                style = Stroke(width = 1.2.dp.toPx())
            )
        }

        // Soft tonal wash behind central hub
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    WarmLinenContainer.copy(alpha = 0.55f),
                    WarmStoneSurface.copy(alpha = 0.25f),
                    Color.Transparent
                ),
                center = hubCenter,
                radius = w * 0.48f
            ),
            radius = w * 0.48f,
            center = hubCenter
        )

        // Curved dashed transfer routes converging toward the hub
        val leftRoute = Path().apply {
            moveTo(-w * 0.05f, h * 0.38f)
            cubicTo(w * 0.16f, h * 0.30f, w * 0.30f, h * 0.28f, w * 0.50f, h * 0.24f)
        }
        drawPath(
            path = leftRoute,
            color = BronzeAccent.copy(alpha = 0.55f),
            style = Stroke(
                width = 1.8.dp.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
            )
        )

        val rightRoute = Path().apply {
            moveTo(w * 1.05f, h * 0.14f)
            cubicTo(w * 0.84f, h * 0.18f, w * 0.68f, h * 0.22f, w * 0.50f, h * 0.24f)
        }
        drawPath(
            path = rightRoute,
            color = WarmUmberSecondary.copy(alpha = 0.45f),
            style = Stroke(
                width = 1.8.dp.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
            )
        )

        // Route waypoint nodes
        val originLeft = Offset(w * 0.16f, h * 0.32f)
        drawCircle(color = PureWhiteSurface, radius = 6.dp.toPx(), center = originLeft)
        drawCircle(color = BronzeAccent, radius = 6.dp.toPx(), center = originLeft, style = Stroke(2.dp.toPx()))

        val originRight = Offset(w * 0.82f, h * 0.175f)
        drawCircle(color = PureWhiteSurface, radius = 6.dp.toPx(), center = originRight)
        drawCircle(color = WarmUmberSecondary, radius = 6.dp.toPx(), center = originRight, style = Stroke(2.dp.toPx()))

        // Lower subtle horizon band
        val band = Path().apply {
            moveTo(0f, h * 0.72f)
            cubicTo(w * 0.32f, h * 0.67f, w * 0.68f, h * 0.75f, w, h * 0.70f)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        drawPath(path = band, color = WarmBeigeSurface.copy(alpha = 0.85f))
    }
}

/**
 * Minimal geometric WayMate monogram mark.
 */
@Composable
fun WayMateBrandMark(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(64.dp)) {
        val w = size.width
        val h = size.height
        val corner = 18.dp.toPx()

        drawRoundRect(
            color = ObsidianInk,
            topLeft = Offset.Zero,
            size = size,
            cornerRadius = CornerRadius(corner, corner)
        )

        val routeStroke = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val wPath = Path().apply {
            moveTo(w * 0.22f, h * 0.34f)
            lineTo(w * 0.36f, h * 0.68f)
            lineTo(w * 0.50f, h * 0.42f)
            lineTo(w * 0.64f, h * 0.68f)
            lineTo(w * 0.78f, h * 0.34f)
        }
        drawPath(path = wPath, color = PureWhiteSurface, style = routeStroke)

        // Subtle route endpoint accent
        drawCircle(
            color = WarmLinenContainer,
            radius = 3.2.dp.toPx(),
            center = Offset(w * 0.78f, h * 0.34f)
        )
    }
}

/**
 * Subtle curved header divider accent used on secondary screens.
 */
@Composable
fun SubtleHeaderBand(
    modifier: Modifier = Modifier,
    height: Dp = 112.dp
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
    ) {
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(WarmBeigeSurface, WarmCreamBackground),
                startY = 0f,
                endY = h
            )
        )

        val arcPath = Path().apply {
            moveTo(0f, h * 0.65f)
            cubicTo(w * 0.30f, h * 0.85f, w * 0.70f, h * 0.45f, w, h * 0.68f)
        }
        drawPath(
            path = arcPath,
            color = SoftSandSurface,
            style = Stroke(width = 1.4.dp.toPx())
        )
    }
}

/**
 * Standard 4-color Google 'G' mark drawn with Canvas arcs.
 */
@Composable
fun GoogleGIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(20.dp)) {
        val strokeWidth = size.minDimension * 0.22f
        val inset = strokeWidth / 2f
        val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)
        val topLeft = Offset(inset, inset)

        drawArc(
            color = Color(0xFF4285F4),
            startAngle = -15f,
            sweepAngle = 105f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
        )
        drawArc(
            color = Color(0xFF34A853),
            startAngle = 88f,
            sweepAngle = 95f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
        )
        drawArc(
            color = Color(0xFFFBBC05),
            startAngle = 180f,
            sweepAngle = 62f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
        )
        drawArc(
            color = Color(0xFFEA4335),
            startAngle = 240f,
            sweepAngle = 92f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
        )
        val barY = size.height * 0.5f
        drawLine(
            color = Color(0xFF4285F4),
            start = Offset(size.width * 0.50f, barY),
            end = Offset(size.width * 0.94f, barY),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Butt
        )
    }
}

enum class AuthEmblemType {
    ENVELOPE,
    ENVELOPE_QUESTION,
    ENVELOPE_CHECK,
    PADLOCK,
    SUCCESS_BADGE
}

@Composable
fun AuthHeaderEmblem(
    type: AuthEmblemType,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.size(68.dp)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val stroke = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

            // Soft circular backing in WarmStoneSurface
            drawCircle(
                color = WarmStoneSurface,
                radius = w * 0.48f,
                center = Offset(w * 0.50f, h * 0.50f)
            )
            drawCircle(
                color = BorderTaupe.copy(alpha = 0.65f),
                radius = w * 0.48f,
                center = Offset(w * 0.50f, h * 0.50f),
                style = Stroke(width = 1.dp.toPx())
            )

            when (type) {
                AuthEmblemType.ENVELOPE,
                AuthEmblemType.ENVELOPE_QUESTION,
                AuthEmblemType.ENVELOPE_CHECK -> {
                    val boxLeft = w * 0.24f
                    val boxTop = h * 0.34f
                    val boxW = w * 0.52f
                    val boxH = h * 0.35f

                    drawRoundRect(
                        color = PureWhiteSurface,
                        topLeft = Offset(boxLeft, boxTop),
                        size = Size(boxW, boxH),
                        cornerRadius = CornerRadius(6.dp.toPx())
                    )
                    drawRoundRect(
                        color = ObsidianInk,
                        topLeft = Offset(boxLeft, boxTop),
                        size = Size(boxW, boxH),
                        cornerRadius = CornerRadius(6.dp.toPx()),
                        style = stroke
                    )
                    val flap = Path().apply {
                        moveTo(boxLeft + 2.dp.toPx(), boxTop + 2.dp.toPx())
                        lineTo(w * 0.50f, boxTop + boxH * 0.58f)
                        lineTo(boxLeft + boxW - 2.dp.toPx(), boxTop + 2.dp.toPx())
                    }
                    drawPath(flap, color = ObsidianInk, style = stroke)

                    if (type == AuthEmblemType.ENVELOPE_CHECK || type == AuthEmblemType.ENVELOPE_QUESTION) {
                        val badgeCenter = Offset(w * 0.72f, h * 0.68f)
                        val badgeRadius = w * 0.14f
                        drawCircle(color = ObsidianPrimary, radius = badgeRadius, center = badgeCenter)
                        drawCircle(color = WarmCreamBackground, radius = badgeRadius, center = badgeCenter, style = Stroke(1.8.dp.toPx()))
                        if (type == AuthEmblemType.ENVELOPE_CHECK) {
                            val check = Path().apply {
                                moveTo(badgeCenter.x - badgeRadius * 0.42f, badgeCenter.y + badgeRadius * 0.05f)
                                lineTo(badgeCenter.x - badgeRadius * 0.08f, badgeCenter.y + badgeRadius * 0.38f)
                                lineTo(badgeCenter.x + badgeRadius * 0.46f, badgeCenter.y - badgeRadius * 0.30f)
                            }
                            drawPath(check, color = PureWhiteSurface, style = Stroke(2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
                        } else {
                            drawArc(
                                color = PureWhiteSurface,
                                startAngle = 200f,
                                sweepAngle = 230f,
                                useCenter = false,
                                topLeft = Offset(badgeCenter.x - badgeRadius * 0.28f, badgeCenter.y - badgeRadius * 0.45f),
                                size = Size(badgeRadius * 0.56f, badgeRadius * 0.52f),
                                style = Stroke(1.8.dp.toPx(), cap = StrokeCap.Round)
                            )
                            drawCircle(
                                color = PureWhiteSurface,
                                radius = 1.4.dp.toPx(),
                                center = Offset(badgeCenter.x, badgeCenter.y + badgeRadius * 0.38f)
                            )
                        }
                    }
                }

                AuthEmblemType.PADLOCK -> {
                    val shackleW = w * 0.28f
                    val shackleH = h * 0.24f
                    drawArc(
                        color = ObsidianInk,
                        startAngle = 180f,
                        sweepAngle = 180f,
                        useCenter = false,
                        topLeft = Offset((w - shackleW) / 2f, h * 0.22f),
                        size = Size(shackleW, shackleH),
                        style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
                    )
                    drawLine(
                        color = ObsidianInk,
                        start = Offset((w - shackleW) / 2f, h * 0.34f),
                        end = Offset((w - shackleW) / 2f, h * 0.44f),
                        strokeWidth = 2.2.dp.toPx()
                    )
                    drawLine(
                        color = ObsidianInk,
                        start = Offset((w + shackleW) / 2f, h * 0.34f),
                        end = Offset((w + shackleW) / 2f, h * 0.44f),
                        strokeWidth = 2.2.dp.toPx()
                    )
                    drawRoundRect(
                        color = PureWhiteSurface,
                        topLeft = Offset(w * 0.28f, h * 0.42f),
                        size = Size(w * 0.44f, h * 0.34f),
                        cornerRadius = CornerRadius(7.dp.toPx())
                    )
                    drawRoundRect(
                        color = ObsidianInk,
                        topLeft = Offset(w * 0.28f, h * 0.42f),
                        size = Size(w * 0.44f, h * 0.34f),
                        cornerRadius = CornerRadius(7.dp.toPx()),
                        style = stroke
                    )
                    drawCircle(color = ObsidianInk, radius = 2.6.dp.toPx(), center = Offset(w * 0.50f, h * 0.56f))
                    drawLine(
                        color = ObsidianInk,
                        start = Offset(w * 0.50f, h * 0.58f),
                        end = Offset(w * 0.50f, h * 0.67f),
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }

                AuthEmblemType.SUCCESS_BADGE -> {
                    val center = Offset(w * 0.50f, h * 0.50f)
                    drawCircle(color = WarmLinenContainer, radius = w * 0.36f, center = center)
                    drawCircle(color = ObsidianPrimary, radius = w * 0.28f, center = center)
                    val check = Path().apply {
                        moveTo(center.x - w * 0.11f, center.y + h * 0.01f)
                        lineTo(center.x - w * 0.02f, center.y + h * 0.11f)
                        lineTo(center.x + w * 0.13f, center.y - h * 0.09f)
                    }
                    drawPath(
                        path = check,
                        color = PureWhiteSurface,
                        style = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }
            }
        }
    }
}
