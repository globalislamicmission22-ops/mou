package com.bidwallet.security

import android.content.Context
import android.util.Base64
import java.nio.charset.StandardCharsets

class EncryptionManager(context: Context) {
    private val keystoreManager = KeystoreManager(context)
    
    private companion object {
        const val PRIVATE_KEY_ALIAS = "bidwallet_private_key"
        const val SEED_ALIAS = "bidwallet_seed"
        const val PASSPHRASE_ALIAS = "bidwallet_passphrase"
    }

    fun encryptPrivateKey(privateKey: String): String {
        val encrypted = keystoreManager.encrypt(
            privateKey.toByteArray(StandardCharsets.UTF_8),
            PRIVATE_KEY_ALIAS
        )
        return Base64.encodeToString(encrypted, Base64.DEFAULT)
    }

    fun decryptPrivateKey(encryptedKey: String): String {
        val encrypted = Base64.decode(encryptedKey, Base64.DEFAULT)
        val decrypted = keystoreManager.decrypt(encrypted, PRIVATE_KEY_ALIAS)
        return String(decrypted, StandardCharsets.UTF_8)
    }

    fun encryptSeed(seed: String): String {
        val encrypted = keystoreManager.encrypt(
            seed.toByteArray(StandardCharsets.UTF_8),
            SEED_ALIAS
        )
        return Base64.encodeToString(encrypted, Base64.DEFAULT)
    }

    fun decryptSeed(encryptedSeed: String): String {
        val encrypted = Base64.decode(encryptedSeed, Base64.DEFAULT)
        val decrypted = keystoreManager.decrypt(encrypted, SEED_ALIAS)
        return String(decrypted, StandardCharsets.UTF_8)
    }
}