package com.android.systemservice

import android.content.Context
import java.io.File

object Logs {
    private const val FILE = "sms_logs.txt"
    private const val MAX_LINES = 200

    private fun file(ctx: Context) = File(ctx.filesDir, FILE)

    @Synchronized
    fun add(ctx: Context, line: String) {
        file(ctx).appendText("[${System.currentTimeMillis()}] $line\n")
        val lines = file(ctx).readLines()
        if (lines.size > MAX_LINES) {
            file(ctx).writeText(lines.takeLast(MAX_LINES).joinToString("\n"))
        }
    }

    fun dump(ctx: Context): String = runCatching { file(ctx).readText() }.getOrDefault("(empty)")

    fun clear(ctx: Context) {
        file(ctx).writeText("")
    }
}
