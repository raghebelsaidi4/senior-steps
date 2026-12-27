package net.senior.rest.api.security;

import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class TokenService {
    public static final long TTL_SECONDS = 3600;
    private static final Base64.Encoder ENC = Base64.getUrlEncoder().withoutPadding();

    public static String issue(AuthUser u) {
        long expires = System.currentTimeMillis() / 1000 + TTL_SECONDS;
        String payload = u.role + "|" + u.id + "|" + u.providerId + "|" + u.branchId + "|" + expires;
        String body = ENC.encodeToString(payload.getBytes(StandardCharsets.UTF_8));
        return body + "." + sign(body);
    }

    /**
     * Returns null when the token is invalid or expired.
     */
    public static AuthUser parse(String token) {
        String[] parts = token.split("\\.");
        if (parts.length != 2 || !MessageDigest.isEqual(
                sign(parts[0]).getBytes(StandardCharsets.UTF_8), parts[1].getBytes(StandardCharsets.UTF_8))) {
            return null;
        }
        String[] p = new String(Base64.getUrlDecoder().decode(parts[0]), StandardCharsets.UTF_8).split("\\|");
        if (Long.parseLong(p[4]) < System.currentTimeMillis() / 1000) return null;
        return new AuthUser(p[0], number(p[1]), number(p[2]), number(p[3]));
    }

    private static Integer number(String s) {
        return "null".equals(s) ? null : Integer.valueOf(s);
    }

    private static String sign(String data) {
        String secret = System.getenv("API_TOKEN_SECRET");
        if (secret == null || secret.length() < 32) {
            throw new IllegalStateException("API_TOKEN_SECRET must contain at least 32 characters");
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return ENC.encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
