package com.vaultkit.security

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ClipboardHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val scope = CoroutineScope(Dispatchers.Main)
    private var clearJob: Job? = null

    fun copyWithAutoClear(label: String, text: String, seconds: Long) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
        clearJob?.cancel()
        if (seconds <= 0) return
        clearJob = scope.launch {
            delay(seconds * 1000)
            clipboard.setPrimaryClip(ClipData.newPlainText("", ""))
        }
    }
}
