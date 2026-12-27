package net.senior.rest.api.security;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;

public final class TokenService {
    public static final long TTL_SECONDS = 3600;
    private static final Base64.Encoder ENCODER = Base64.getUrlEncoder().withoutPadding();
    private static final Base64.Decoder DECODER = Base64.getUrlDecoder();

    private TokenService() { }

    public static String issue(AuthUser user) {
        long expiresAt = System.currentTimeMillis() / 1000 + TTL_SECONDS;
        String payload = user.role() + "|" + user.id() + "|" + user.providerId() + "|"
                + user.branchId() + "|" + expiresAt;
        String body = ENCODER.encodeToString(payload.getBytes(StandardCharsets.UTF_8));
        return body + "." + sign(body);
    }

    /** Returns null for malformed, tampered, or expired tokens. */
    public static AuthUser parse(String token) {
        try {
            if (token == null || token.isBlank()) return null;
            String[] parts = token.split("\\.", -1);
            if (parts.length != 2) return null;
            byte[] expected = sign(parts[0]).getBytes(StandardCharsets.UTF_8);
            byte[] actual = parts[1].getBytes(StandardCharsets.UTF_8);
            if (!MessageDigest.isEqual(expected, actual)) return null;

            String[] values = new String(DECODER.decode(parts[0]), StandardCharsets.UTF_8).split("\\|", -1);
            if (values.length != 5) return null;
            long expiresAt = Long.parseLong(values[4]);
            if (expiresAt <= System.currentTimeMillis() / 1000) return null;
            String role = values[0];
            if (!role.equals("ADMIN") && !role.equals("PROVIDER") && !role.equals("CONSUMER")) return null;
            return new AuthUser(role, number(values[1]), number(values[2]), number(values[3]));
        } catch (RuntimeException ex) {
            return null;
        }
    }

    private static Integer number(String value) {
        return "null".equals(value) ? null : Integer.valueOf(value);
    }

    private static String sign(String data) {
        String secret = System.getenv("API_TOKEN_SECRET");
        if (secret == null || secret.length() < 32) {
            throw new IllegalStateException("API_TOKEN_SECRET must contain at least 32 characters");
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return ENCODER.encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException("Unable to sign authentication token", ex);
        }
    }
}
