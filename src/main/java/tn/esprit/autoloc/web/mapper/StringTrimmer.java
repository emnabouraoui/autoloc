package tn.esprit.autoloc.web.mapper;

/**
 * Normalise les chaînes de caractères pendant le mapping DTO ↔ entité.
 */
public final class StringTrimmer {

    private StringTrimmer() {
    }

    public static String trim(String value) {
        return value == null ? null : value.trim();
    }
}
