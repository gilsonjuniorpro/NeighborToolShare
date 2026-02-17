package com.neighbortoolshare.core.logging

import android.util.Log
import javax.inject.Inject

/**
 * Thin logging facade so mock/data layers do not depend on Android Log directly in tests.
 */
interface AppLog {
    fun d(tag: String, message: String)
    fun i(tag: String, message: String)
    fun w(tag: String, message: String, throwable: Throwable? = null)
    fun e(tag: String, message: String, throwable: Throwable? = null)
}

class AndroidAppLog @Inject constructor() : AppLog {
    override fun d(tag: String, message: String) {
        Log.d(tag, message)
    }

    override fun i(tag: String, message: String) {
        Log.i(tag, message)
    }

    override fun w(tag: String, message: String, throwable: Throwable?) {
        if (throwable == null) Log.w(tag, message) else Log.w(tag, message, throwable)
    }

    override fun e(tag: String, message: String, throwable: Throwable?) {
        if (throwable == null) Log.e(tag, message) else Log.e(tag, message, throwable)
    }
}

class RecordingAppLog : AppLog {
    data class Entry(
        val level: String,
        val tag: String,
        val message: String,
        val throwable: Throwable? = null,
    )

    private val _entries = mutableListOf<Entry>()
    val entries: List<Entry> get() = _entries.toList()

    override fun d(tag: String, message: String) {
        _entries += Entry("D", tag, message)
    }

    override fun i(tag: String, message: String) {
        _entries += Entry("I", tag, message)
    }

    override fun w(tag: String, message: String, throwable: Throwable?) {
        _entries += Entry("W", tag, message, throwable)
    }

    override fun e(tag: String, message: String, throwable: Throwable?) {
        _entries += Entry("E", tag, message, throwable)
    }

    fun clear() {
        _entries.clear()
    }
}
