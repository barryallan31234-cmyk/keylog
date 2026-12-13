package com.local.keylog

import android.content.Context
import java.io.File

object Logger {

    private const val NAME = "keylog.txt"
    private const val ROTATE_AT = 5L * 1024 * 1024 // 5 MB

    fun file(ctx: Context): File {
        val dir = ctx.getExternalFilesDir(null) ?: ctx.filesDir
        return File(dir, NAME)
    }

    @Synchronized
    fun append(ctx: Context, line: String) {
        try {
            val f = file(ctx)
            if (f.exists() && f.length() > ROTATE_AT) {
                val old = File(f.parentFile, "keylog.old.txt")
                old.delete()
                f.renameTo(old)
            }
            f.appendText(line + "\n")
        } catch (_: Exception) {
        }
    }

    fun read(ctx: Context): String =
        try { file(ctx).readText() } catch (_: Exception) { "" }

    fun clear(ctx: Context) {
        try { file(ctx).delete() } catch (_: Exception) {}
    }
}
