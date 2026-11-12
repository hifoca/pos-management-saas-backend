package com.phamphu.saas.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

/**
 * Encrypts store payment secrets before they are persisted and decrypts them
 * only inside the backend when a payment operation needs the original value.
 * thuật toán AES-256-GCM để mã hóa dữ liệu
 */
@Service
public class PaymentSecretCryptoService {

    private static final String FORMAT_PREFIX = "v1:";
    private static final String CIPHER_ALGORITHM = "AES/GCM/NoPadding";
    private static final int AES_KEY_BYTES = 32;
    private static final int NONCE_BYTES = 12;
    private static final int AUTH_TAG_BITS = 128;

    private final SecretKeySpec encryptionKey;
    private final SecureRandom secureRandom = new SecureRandom();

    public PaymentSecretCryptoService(
            @Value("${app.crypto.key-base64}") String keyBase64
    ) {
        final byte[] keyBytes;
        try {
            keyBytes = Base64.getDecoder().decode(keyBase64);
        } catch (IllegalArgumentException exception) {
            throw new IllegalStateException(
                    "app.crypto.key-base64 must be a Base64-encoded 32-byte key",
                    exception
            );
        }

        if (keyBytes.length != AES_KEY_BYTES) {
            throw new IllegalStateException(
                    "app.crypto.key-base64 must decode to exactly 32 bytes"
            );
        }

        this.encryptionKey = new SecretKeySpec(keyBytes, "AES");
    }

    public String encrypt(String plaintext) {
        if (plaintext == null || plaintext.isBlank()) {
            throw new IllegalArgumentException("Secret value is required");
        }

        try {
            byte[] nonce = new byte[NONCE_BYTES];
            secureRandom.nextBytes(nonce);

            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            cipher.init(
                    Cipher.ENCRYPT_MODE,
                    encryptionKey,
                    new GCMParameterSpec(AUTH_TAG_BITS, nonce)
            );
            // GCM output contains ciphertext followed by the authentication tag.
            byte[] ciphertextAndTag = cipher.doFinal(
                    plaintext.getBytes(StandardCharsets.UTF_8)
            );
            byte[] storedValue = ByteBuffer.allocate(nonce.length + ciphertextAndTag.length)
                    .put(nonce)
                    .put(ciphertextAndTag)
                    .array();

            return FORMAT_PREFIX + Base64.getEncoder().encodeToString(storedValue);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Could not encrypt payment secret", exception);
        }
    }

    public String decrypt(String encryptedValue) {
        if (encryptedValue == null || encryptedValue.isBlank()) {
            return null;
        }
        if (!encryptedValue.startsWith(FORMAT_PREFIX)) {
            throw new IllegalStateException("Payment secret has an unsupported encryption format");
        }

        final byte[] storedValue;
        try {
            storedValue = Base64.getDecoder().decode(
                    encryptedValue.substring(FORMAT_PREFIX.length())
            );
        } catch (IllegalArgumentException exception) {
            throw new IllegalStateException("Stored payment secret is not valid Base64", exception);
        }

        if (storedValue.length <= NONCE_BYTES) {
            throw new IllegalStateException("Stored payment secret is incomplete");
        }

        byte[] nonce = Arrays.copyOfRange(storedValue, 0, NONCE_BYTES);
        byte[] ciphertextAndTag = Arrays.copyOfRange(
                storedValue,
                NONCE_BYTES,
                storedValue.length
        );

        try {
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            cipher.init(
                    Cipher.DECRYPT_MODE,
                    encryptionKey,
                    new GCMParameterSpec(AUTH_TAG_BITS, nonce)
            );
            byte[] plaintext = cipher.doFinal(ciphertextAndTag);
            return new String(plaintext, StandardCharsets.UTF_8);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException(
                    "Could not decrypt payment secret; verify the encryption key and stored data",
                    exception
            );
        }
    }
}
