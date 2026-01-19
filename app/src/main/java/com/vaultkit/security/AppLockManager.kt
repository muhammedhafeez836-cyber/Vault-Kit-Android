package com.vaultkit.security

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import com.vaultkit.data.db.DatabaseProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppLockManager @Inject constructor(
    private val databaseProvider: DatabaseProvider
) : LifecycleEventObserver {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val _isUnlocked = MutableStateFlow(false)
    val isUnlocked: StateFlow<Boolean> = _isUnlocked

    private var autoLockSeconds: Long = 30
    private var lastInteraction: Long = System.currentTimeMillis()
    private var timerJob: Job? = null
    private var currentPassphrase: ByteArray? = null

    fun unlock(passphrase: ByteArray) {
        databaseProvider.open(passphrase)
        currentPassphrase = passphrase
        _isUnlocked.value = true
        touch()
        startTimer()
    }

    fun lock() {
        databaseProvider.close()
        currentPassphrase = null
        _isUnlocked.value = false
        timerJob?.cancel()
    }

    fun touch() {
        if (_isUnlocked.value) {
            lastInteraction = System.currentTimeMillis()
        }
    }

    fun updateAutoLockSeconds(seconds: Long) {
        autoLockSeconds = seconds
    }

    fun getPassphrase(): ByteArray? = currentPassphrase

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = scope.launch {
            while (_isUnlocked.value) {
                delay(1_000)
                if (autoLockSeconds <= 0) continue
                val elapsed = System.currentTimeMillis() - lastInteraction
                if (elapsed >= autoLockSeconds * 1000) {
                    lock()
                }
            }
        }
    }

    override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
        if (event == Lifecycle.Event.ON_STOP) {
            lock()
        }
    }
}
