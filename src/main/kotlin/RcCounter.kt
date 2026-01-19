package io.github.ole

import androidx.compose.remote.core.operations.TextFromFloat
import androidx.compose.remote.core.operations.Utils
import androidx.compose.remote.core.operations.layout.managers.RowLayout
import androidx.compose.remote.core.operations.layout.modifiers.HostNamedActionOperation
import androidx.compose.remote.creation.JvmRcPlatformServices
import androidx.compose.remote.creation.Rc
import androidx.compose.remote.creation.RemoteComposeContextAndroid
import androidx.compose.remote.creation.RemoteComposeWriter
import androidx.compose.remote.creation.actions.HostAction
import androidx.compose.remote.creation.actions.ValueIntegerExpressionChange
import androidx.compose.remote.creation.modifiers.RoundedRectShape

object RcCounter {
    fun writer(initialCount: Int, range: IntRange = 0..1000): RemoteComposeWriter {
        return RemoteComposeContextAndroid(
            width = 360,
            height = 128,
            contentDescription = "Count",
            apiLevel = 6,
            profiles = 0,
            platform = JvmRcPlatformServices()
        ) {
            val currentCount = addNamedInt("count", initialCount)
            val currentCountId = Utils.idFromLong(currentCount)
            val decrementCount = integerExpression(currentCount, RemoteComposeWriter.L_DECR,
                range.first.toLong(), RemoteComposeWriter.L_MAX)
            val decrementCountId = Utils.idFromLong(decrementCount)
            val incrementCount = integerExpression(currentCount,  RemoteComposeWriter.L_INCR,
                range.last.toLong(), RemoteComposeWriter.L_MIN)
            val incrementCountId = Utils.idFromLong(incrementCount)
            val currentCountText = createTextFromFloat(asFloatId(currentCount), 3, 0,
                TextFromFloat.PAD_PRE_NONE or TextFromFloat.PAD_AFTER_NONE)
            root {
                row(
                    Modifier.fillMaxWidth().wrapContentHeight(),
                    vertical = RowLayout.CENTER,
                    horizontal = RowLayout.CENTER
                ) {
                    val height = 128
                    val textWidth = height * 2
                    val textHeight = 108
                    val cornerRadius = height / 2f
                    val clipRect = RoundedRectShape(cornerRadius, cornerRadius, cornerRadius, cornerRadius)
                    val subtractImage = ResourceExt.getBitmapFromFile("src/main/resources/subtract.png")?.let { addBitmap(it) } ?: 0
                    val plusImage = ResourceExt.getBitmapFromFile("src/main/resources/plus.png")?.let { addBitmap(it) } ?: 0

                    image(
                        imageId = subtractImage,
                        scaleType = Rc.ImageScale.INSIDE,
                        alpha = 1.0f,
                        modifier = Modifier.size(height)
                            .clip(clipRect)
                            .background(0xAA0000FF.toInt())
                            .onClick(
                                ValueIntegerExpressionChange(currentCountId, decrementCountId),
                                HostAction("subtract:remote", INT_TYPE, currentCountId.toInt())
                            )
                    )
                    text(
                        textId = currentCountText,
                        color = 0xFF00FFFF.toInt(),
                        fontSize = 96f,
                        textAlign = Rc.Text.ALIGN_CENTER,
                        maxLines = 1,
                        modifier = Modifier.width(textWidth).height(textHeight)
                    )
                    image(
                        imageId = plusImage,
                        scaleType = Rc.ImageScale.INSIDE,
                        alpha = 1.0f,
                        modifier = Modifier.size(height)
                            .clip(clipRect)
                            .background(0xAA0000FF.toInt())
                            .onClick(
                                ValueIntegerExpressionChange(currentCountId, incrementCountId),
                                HostAction("plus:remote", INT_TYPE, currentCountId.toInt())
                            )
                    )
                }
            }
        }.writer
    }

    private const val FLOAT_TYPE: Int = HostNamedActionOperation.FLOAT_TYPE
    private const val INT_TYPE: Int = HostNamedActionOperation.INT_TYPE
    private const val STRING_TYPE: Int = HostNamedActionOperation.STRING_TYPE
    private const val FLOAT_ARRAY_TYPE: Int = HostNamedActionOperation.FLOAT_ARRAY_TYPE
}