import java.time.LocalDate;
import java.util.Objects;

public final class Member {
    private final String id;
    private final String fullName;
    private final Email email;
    private final LocalDate registrationDate;

    public Member(String id, String fullName, Email email, LocalDate registrationDate) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID obligatoire");
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException("Nom obligatoire");
        if (email == null) throw new IllegalArgumentException("Email obligatoire");
        if (registrationDate == null || registrationDate.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Date d’inscription invalide");

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.registrationDate = registrationDate;
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public Email getEmail() { return email; }
    public LocalDate getRegistrationDate() { return registrationDate; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member m)) return false;
        return id.equals(m.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Member[" + fullName + ", " + email + "]";
    }
}
