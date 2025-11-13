import java.util.*;

public final class Library {
    private final Set<Book> books = new HashSet<>();
    private final Set<Member> members = new HashSet<>();
    private final Set<Loan> loans = new HashSet<>();

    public void addBook(Book book) {
        if (book == null) throw new IllegalArgumentException("Livre nul");
        books.add(book);
    }

    public void registerMember(Member member) {
        if (member == null) throw new IllegalArgumentException("Membre nul");
        members.add(member);
    }

    public void loanBook(Book book, Member member) {
        if (!books.contains(book)) throw new IllegalArgumentException("Livre inconnu");
        if (!members.contains(member)) throw new IllegalArgumentException("Membre inconnu");

        Loan loan = new Loan(book, member, java.time.LocalDate.now(),
                java.time.LocalDate.now().plusDays(14));
        loans.add(loan);
    }

    public Set<Book> getBooks() {
        return Collections.unmodifiableSet(books);
    }

    public Set<Member> getMembers() {
        return Collections.unmodifiableSet(members);
    }

    public Set<Loan> getCurrentLoans() {
        return Collections.unmodifiableSet(loans);
    }
}
