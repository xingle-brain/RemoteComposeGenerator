package io.github.ole

import java.io.File

@Suppress("MISSING_DEPENDENCY_IN_INFERRED_TYPE_ANNOTATION_WARNING")
fun main() {
    println("Hello, Main!")
    if (!File("out").exists()) {
        File("out").mkdirs()
    }
    RcSimple.writer().encodeToByteArray().let {
        println("Simple size: ${it.size}")
        val file = File("out/simple.bin")
        file.writeBytes(it)
        println("File size: ${file.length()}")
    }
    RcCounter.writer(5).encodeToByteArray().let {
        println("Counter size: ${it.size}")
        val file = File("out/counter.bin")
        file.writeBytes(it)
        println("File size: ${file.length()}")
    }
    RcClock.writer().encodeToByteArray().let {
        println("Clock size: ${it.size}")
        val file = File("out/clock.bin")
        file.writeBytes(it)
        println("File size: ${file.length()}")
    }
    RcAnimation.ball().encodeToByteArray().let {
        println("Ball size: ${it.size}")
        val file = File("out/ball.bin")
        file.writeBytes(it)
        println("File size: ${file.length()}")
    }
}