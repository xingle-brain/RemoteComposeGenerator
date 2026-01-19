package io.github.ole

import androidx.compose.remote.core.RemoteContext
import androidx.compose.remote.core.operations.layout.managers.BoxLayout
import androidx.compose.remote.creation.JvmRcPlatformServices
import androidx.compose.remote.creation.RFloat
import androidx.compose.remote.creation.RemoteComposeContextAndroid
import androidx.compose.remote.creation.RemoteComposeWriter
import androidx.compose.remote.creation.max
import androidx.compose.remote.creation.min

object RcAnimation {
    fun ball(): RemoteComposeWriter {
        return RemoteComposeContextAndroid(
            500, 500,
            "sd", 6, 0,
            JvmRcPlatformServices()
        ) {
            root {
                box(
                    Modifier.fillMaxWidth().fillMaxHeight(),
                    BoxLayout.START,
                    BoxLayout.START,
                ) {
                    canvas(Modifier.fillMaxSize()) {
                        // background rect
                        painter.setColor(0xFFDAEFCF.toInt()).commit()
                        val w = ComponentWidth()
                        val h = ComponentWidth()
                        drawRoundRect(0f, 0f, w.toFloat(), h.toFloat(), 10f, 10f)

                        // center circle
                        painter.setColor(0xFF053117.toInt()).commit()
                        val cx = w / 2f
                        val cy = h / 2f
                        painter.setColor(0xFF59584C.toInt()).setAlpha(1f).setShader(0).commit()
                        drawCircle((cy).toFloat(), (cx).toFloat(), 40f)

                        // acceleration are based on the gravity sensor
                        // a ball falls with gravity to a position calculated based on accelerations
                        val ax = rf(RemoteContext.FLOAT_ACCELERATION_X) * -5f // current x sensor acceleration * -5f
                        val ay = rf(RemoteContext.FLOAT_ACCELERATION_Y) * 5f // current y sensor acceleration * 5f
                        drawCircle((cx + ax * 10f).toFloat(), (cy + ay * 10f).toFloat(), 40f)

                        // a ball falls with gravity to the same position, but in a different pattern with above ball
                        painter.setColor(0xFF8D6376.toInt()).setAlpha(1f).setShader(0).commit()
                        val ax1 = rf(floatExpression(floatArrayOf(ax.toFloat()),
                            spring(30f, 10f, 0.001f, 0)))
                        val ay1 = rf(floatExpression(floatArrayOf(ay.toFloat()),
                            spring(30f, 10f, 0.001f, 0)))
                        drawCircle((cx + ax1 * 10f).toFloat(), (cy + ay1 * 10f).toFloat(), 32f)

                        // a ball falls with gravity to a finely-calculated position based on accelerations
                        val pCount = 1
                        val event = ContinuousSec().toFloat()
                        painter.setColor(0xFF002AFF.toInt()).setAlpha(1f).setShader(0).commit()
                        impulse(2000f, event) {
                            val variables = FloatArray(4)
                            val initExp = arrayOf(
                                floatArrayOf(cx.toFloat()), floatArrayOf(cy.toFloat()),
                                floatArrayOf(0f), floatArrayOf(0f)
                            )
                            val ps = createParticles(
                                variables, initExp, pCount
                            )
                            val px = RFloat(writer, variables[0])
                            val py = RFloat(writer, variables[1])
                            val dx = RFloat(writer, variables[2])
                            val dy = RFloat(writer, variables[3])

                            val dt = RFloat(0.1f)
                            impulseProcess {
                                val animExp = arrayOf(
                                    min(max(0f, px + dx * dt), w).array,
                                    min(max(0f, py + dy * dt), h).array,
                                    (dx + dt * ax - dx * 0.2f).array,
                                    (dy + dt * ay - dy * 0.2f).array,
                                )
                                particlesLoop(ps, null, animExp) {
                                    drawCircle(px.toFloat(), py.toFloat(), 32f)
                                }
                            }
                        }
                    }
                }
            }
        }.writer
    }
}