package com.venomcoding.venom_coding_api.coding.application.util;

public final class ReleaseCodeUtil {

    private ReleaseCodeUtil() {
    }

    public static long toNumber(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Release code cannot be null or blank");
        }

        long value = 0L;
        String normalized = code.trim().toLowerCase();

        for (char ch : normalized.toCharArray()) {
            if (ch < 'a' || ch > 'z') {
                throw new IllegalArgumentException("Invalid character in release code: " + ch);
            }
            value = value * 26 + (ch - 'a' + 1);
        }
        return value;
    }

    public static String fromNumber(long value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Value must be positive");
        }

        StringBuilder sb = new StringBuilder();
        long n = value;

        while (n > 0) {
            n--; // shift to 0-based
            int remainder = (int) (n % 26);
            char ch = (char) ('a' + remainder);
            sb.append(ch);
            n = n / 26;
        }

        return sb.reverse().toString();
    }

    public static String nextCode(String current) {
        if (current == null || current.isBlank()) {
            return "a"; // first ever release
        }
        long currentVal = toNumber(current);
        return fromNumber(currentVal + 1);
    }
}
