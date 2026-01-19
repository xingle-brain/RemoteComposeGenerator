package io.github.ole

import java.awt.image.BufferedImage
import java.io.File
import java.io.IOException
import java.net.URI
import javax.imageio.ImageIO

object ResourceExt {
    fun getBitmapFromFile(file: String): BufferedImage? {
        return try {
            ImageIO.read(File(file))
        } catch (e: IOException) {
            null
        }
    }

    fun getBitmapFromUrl(url: String): BufferedImage? {
        return try {
            ImageIO.read(URI(url).toURL())
        } catch (e: IOException) {
            null
        }
    }
}