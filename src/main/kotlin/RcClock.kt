package io.github.ole

import android.graphics.Paint
import androidx.compose.remote.core.operations.layout.managers.BoxLayout
import androidx.compose.remote.creation.JvmRcPlatformServices
import androidx.compose.remote.creation.RemoteComposeContextAndroid
import androidx.compose.remote.creation.RemoteComposeWriter
import androidx.compose.remote.creation.cos
import androidx.compose.remote.creation.min
import androidx.compose.remote.creation.sin

object RcClock {
    fun writer(): RemoteComposeWriter {
        return RemoteComposeContextAndroid(
            width = 360,
            height = 360,
            contentDescription = "Clock",
            apiLevel = 6,
            profiles = 0,
            platform = JvmRcPlatformServices(),
        ) {
            root {
                box(Modifier.fillMaxSize(), BoxLayout.START, BoxLayout.START) {
                    canvas(Modifier.fillMaxSize()) {
                        val w = ComponentWidth()
                        val h = ComponentHeight()
                        val cx = w / 2f
                        val cy = h / 2f
                        val rad = min(cx, cy)

                        painter
                            .setColor(0xFFBB0055.toInt())
                            .commit()
                        drawRoundRect(0, 0, w, h, rad / 4f, rad / 4f)

                        painter
                            .setColor(0xFF005599.toInt())
                            .setStrokeWidth(36f)
                            .setStrokeCap(Paint.Cap.ROUND)
                            .commit()
                        save() {
                            rotate(Hour() * 30f, cx, cy)
                            drawLine(cx, cy, cx, cy - rad / 2f)
                        }

                        painter
                            .setColor(0xFF558800.toInt())
                            .setStrokeWidth(24f)
                            .setStrokeCap(Paint.Cap.ROUND)
                            .commit()
                        save() {
                            rotate(Minutes() * 6f, cx, cy)
                            drawLine(cx, cy, cx, cy - rad * 0.8f)
                        }

                        painter
                            .setColor(0xFFCCCCCC.toInt())
                            .setStrokeWidth(4f)
                            .commit()
                        drawLine(
                            cx,
                            cy,
                            w / 2f + rad * 0.9f * sin(ContinuousSec() * (2 * Math.PI.toFloat() / 60f)),
                            h / 2f - rad * 0.9f * cos(ContinuousSec() * (2 * Math.PI.toFloat() / 60f)),
                        )
                    }
                }
            }
        }.writer
    }
}