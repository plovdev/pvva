package org.plovdev.pvva.utils;

import org.jspecify.annotations.NonNull;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.NoSuchElementException;

public class DataUtils {
    private static final HexFormat HEX_FORMAT = HexFormat.of();

    public static String getSystemPluginId(String pluginId, String developerId) {
        String rawSystemId = pluginId + '\u0000' + developerId;
        return hashBytes(rawSystemId.getBytes(StandardCharsets.US_ASCII), "SHA-256");
    }

    public static String hashBytes(byte @NonNull [] content, String hashName) {
        try {
            MessageDigest digest = MessageDigest.getInstance(hashName);
            return formatHex(digest.digest(content));
        } catch (NoSuchAlgorithmException e) {
            throw new NoSuchElementException("Hash algorithm " + hashName + " no found", e);
        }
    }

    public static byte[] parseHex(String hexStr) {
        return HEX_FORMAT.parseHex(hexStr);
    }

    public static String formatHex(byte[] hex) {
        return HEX_FORMAT.formatHex(hex);
    }
}