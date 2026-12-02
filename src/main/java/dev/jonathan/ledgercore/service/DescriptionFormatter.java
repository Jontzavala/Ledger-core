package dev.jonathan.ledgercore.service;

import org.apache.commons.text.StringEscapeUtils;

public final class DescriptionFormatter {
    private DescriptionFormatter() {}

    /** Escapes a journal entry description for safe display. */
    public static String forDisplay(String description) {
        return description == null ? "" : StringEscapeUtils.escapeHtml4(description.trim());
    }
}
