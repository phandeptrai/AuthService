package com.demo.utils;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Base64;

public class JwtUtil {

    private static final String HMAC_ALG = "HmacSHA256";
    // Demo secret; in production load from env/secret manager
    private static final String SECRET = "demo-super-secret-key-please-change";

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static String generateToken(String subject, long ttlMillis) {
        try {
            Map<String, Object> header = new HashMap<>();
            header.put("alg", "HS256");
            header.put("typ", "JWT");

            long now = System.currentTimeMillis();
            Map<String, Object> payload = new HashMap<>();
            payload.put("sub", subject);
            payload.put("iat", now / 1000);
            payload.put("exp", (now + ttlMillis) / 1000);

            String headerB64 = base64UrlEncode(MAPPER.writeValueAsBytes(header));
            String payloadB64 = base64UrlEncode(MAPPER.writeValueAsBytes(payload));
            String signingInput = headerB64 + "." + payloadB64;
            String signature = sign(signingInput);
            return signingInput + "." + signature;
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate JWT", e);
        }
    }

    public static boolean verifyToken(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) return false;
            String signingInput = parts[0] + "." + parts[1];
            String expectedSig = sign(signingInput);
            if (!constantTimeEquals(expectedSig, parts[2])) return false;

            byte[] payloadJson = base64UrlDecode(parts[1]);
            @SuppressWarnings("unchecked")
            Map<String, Object> payload = MAPPER.readValue(payloadJson, Map.class);
            Object exp = payload.get("exp");
            if (exp instanceof Number) {
                long expSec = ((Number) exp).longValue();
                long nowSec = System.currentTimeMillis() / 1000;
                return nowSec < expSec;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public static String getSubject(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) return null;
            byte[] payloadJson = base64UrlDecode(parts[1]);
            @SuppressWarnings("unchecked")
            Map<String, Object> payload = MAPPER.readValue(payloadJson, Map.class);
            Object sub = payload.get("sub");
            return sub != null ? sub.toString() : null;
        } catch (Exception e) {
            return null;
        }
    }

    private static String sign(String data) throws Exception {
        Mac mac = Mac.getInstance(HMAC_ALG);
        SecretKeySpec keySpec = new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), HMAC_ALG);
        mac.init(keySpec);
        byte[] sig = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return base64UrlEncode(sig);
    }

    private static String base64UrlEncode(byte[] bytes) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private static byte[] base64UrlDecode(String str) {
        return Base64.getUrlDecoder().decode(str);
    }

    private static boolean constantTimeEquals(String a, String b) {
        if (a == null || b == null) return false;
        if (a.length() != b.length()) return false;
        int result = 0;
        for (int i = 0; i < a.length(); i++) {
            result |= a.charAt(i) ^ b.charAt(i);
        }
        return result == 0;
    }
}





