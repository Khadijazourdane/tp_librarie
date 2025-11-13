import java.util.Objects;

public record Isbn(String value) {
    private static final String ISBN_PATTERN = "^(97(8|9))?\\d{9}(\\d|X)$";

    public Isbn {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("ISBN manquant");
        String normalized = value.replaceAll("-", "");
        if (!normalized.matches(ISBN_PATTERN))
            throw new IllegalArgumentException("Format ISBN invalide : " + value);
        value = normalized;
    }

    @Override
    public String toString() {
        return value;
    }
}
