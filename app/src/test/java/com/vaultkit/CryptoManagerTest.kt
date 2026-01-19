package com.vaultkit

import com.vaultkit.security.CryptoManager
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class CryptoManagerTest {
    private val crypto = CryptoManager()

    @Test
    fun deriveKeyIsStableWithSameSalt() {
        val salt = crypto.generateSalt()
        val key1 = crypto.deriveKey("1234", salt)
        val key2 = crypto.deriveKey("1234", salt)
        assertArrayEquals(key1, key2)
    }

    @Test
    fun deriveKeyChangesWithDifferentPin() {
        val salt = crypto.generateSalt()
        val key1 = crypto.deriveKey("1234", salt)
        val key2 = crypto.deriveKey("4321", salt)
        assertNotEquals(crypto.toBase64(key1), crypto.toBase64(key2))
    }
}
