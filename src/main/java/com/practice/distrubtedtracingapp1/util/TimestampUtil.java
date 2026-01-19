package com.practice.distrubtedtracingapp1.util;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class TimestampUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")
                    .withZone(ZoneOffset.UTC);

    public static String getCurrentTimestamp() {
        return FORMATTER.format(Instant.now());
    }

    public static void main(String[] args) {
        System.out.println(getCurrentTimestamp());
        // Example: 2025-08-17T11:35:42Z
    }
}
