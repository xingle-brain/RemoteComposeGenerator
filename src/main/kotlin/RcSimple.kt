package io.github.ole

import androidx.compose.remote.core.operations.TextFromFloat
import androidx.compose.remote.core.operations.Utils
import androidx.compose.remote.core.operations.layout.managers.BoxLayout
import androidx.compose.remote.creation.JvmRcPlatformServices
import androidx.compose.remote.creation.RemoteComposeContextAndroid
import androidx.compose.remote.creation.RemoteComposeWriter
import androidx.compose.remote.creation.actions.ValueFloatChange

object RcSimple {
    fun writer(): RemoteComposeWriter {
        return RemoteComposeContextAndroid(
            width = 360,
            height = 128,
            contentDescription = "Oh",
            apiLevel = 6,
            profiles = 0,
            platform = JvmRcPlatformServices()
        ) {
            val number = addNamedFloat("number", 1.0f)
            val contentId = createTextFromFloat(number, 3, 0,
                TextFromFloat.PAD_PRE_NONE or TextFromFloat.PAD_AFTER_NONE)
            root {
                box(
                    Modifier.fillMaxSize().background(0xFF0000FF.toInt()),
                    vertical = BoxLayout.CENTER,
                    horizontal = BoxLayout.CENTER
                ) {
                    text(
                        stringId = contentId,
                        color = 0xFFFFFFFF.toInt(),
                        fontSize = 64f,
                        modifier = Modifier.wrapContentSize()
                            .onClick(
                                ValueFloatChange(Utils.idFromNan(number), 999f)
                            )
                    )
                }
            }
        }.writer
    }
}