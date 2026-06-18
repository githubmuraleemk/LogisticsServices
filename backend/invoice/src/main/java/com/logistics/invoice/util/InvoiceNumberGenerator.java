package com.logistics.invoice.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class InvoiceNumberGenerator {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd");

    private InvoiceNumberGenerator() {
        // Utility class
    }

    public static String generate(
            String regionCode,
            Long sequence) {

        String datePart =
                LocalDate.now().format(DATE_FORMAT);

        return regionCode.toUpperCase()
                + "-INV-"
                + datePart
                + "-"
                + String.format("%06d", sequence);
    }
}