package com.gitgalaxy.modernized.service;

import com.gitgalaxy.modernized.cobolrt.Cobol;
import com.gitgalaxy.modernized.cobolrt.Field;
import java.math.BigDecimal;
import java.nio.charset.Charset;

/** Static COBOL-to-Java field conversion helpers for {@link Lgicus01Service}. */
public final class Lgicus01ServiceCodec {

    private Lgicus01ServiceCodec() {}

    /** Decode a COBOL alphanumeric/alphabetic field to a Java String. */
    public static String decodeString(Field field, Charset cs) {
        return Cobol.text(field, cs);
    }

    /** Decode a COBOL alphanumeric field to a right-trimmed Java String. */
    public static String decodeTrimmedString(Field field, Charset cs) {
        return trimTrailingSpaces(Cobol.text(field, cs));
    }

    /** Encode a Java String into a COBOL alphanumeric/alphabetic field (space-padded). */
    public static void encodeString(String value, Field target, Charset cs) {
        Cobol.move(value == null ? "" : value, target, cs);
    }

    /** Decode a COBOL numeric field (zoned, packed, or binary) to a BigDecimal. */
    public static BigDecimal decodeDecimal(Field field, Charset cs) {
        return Cobol.num(field, cs);
    }

    /** Encode a BigDecimal into a COBOL numeric field without rounding. */
    public static void encodeDecimal(BigDecimal value, Field target, Charset cs) {
        Cobol.store(target, value == null ? BigDecimal.ZERO : value, false, cs);
    }

    /** Decode an unscaled COBOL numeric field to a primitive Java long. */
    public static long decodeLong(Field field, Charset cs) {
        return Cobol.num(field, cs).longValue();
    }

    /** Encode a primitive Java long into a COBOL numeric field. */
    public static void encodeLong(long value, Field target, Charset cs) {
        Cobol.store(target, BigDecimal.valueOf(value), false, cs);
    }

    /** Copy a fixed-width byte slice out of a COBOL field. */
    public static byte[] decodeBytes(Field field) {
        return field.raw();
    }

    /** Copy raw bytes into a COBOL field, truncating or zero-padding to field length. */
    public static void encodeBytes(byte[] src, Field target) {
        int len = target.length();
        byte[] buf = new byte[len];
        if (src != null && src.length > 0) {
            System.arraycopy(src, 0, buf, 0, Math.min(src.length, len));
        }
        target.putRaw(buf);
    }

    /** Right-pad or truncate a Java String to a fixed COBOL character width. */
    public static String padRight(String value, int width) {
        String s = value == null ? "" : value;
        if (s.length() >= width) {
            return s.substring(0, width);
        }
        StringBuilder sb = new StringBuilder(width);
        sb.append(s);
        for (int i = s.length(); i < width; i++) {
            sb.append(' ');
        }
        return sb.toString();
    }

    /** Strip trailing ASCII spaces from a decoded COBOL string. */
    public static String trimTrailingSpaces(String value) {
        if (value == null || value.isEmpty()) return "";
        int end = value.length();
        while (end > 0 && value.charAt(end - 1) == ' ') {
            end--;
        }
        return value.substring(0, end);
    }
}
