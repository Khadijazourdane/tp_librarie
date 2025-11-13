import java.time.LocalDate;
import java.util.Objects;

public final class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null || member == null)
            throw new IllegalArgumentException("Livre et adhérent obligatoires");
        if (loanDate == null || dueDate == null || dueDate.isBefore(loanDate))
            throw new IllegalArgumentException("Dates invalides");

        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ONGOING;
    }

    public void updateStatus() {
        if (status == LoanStatus.ONGOING && LocalDate.now().isAfter(dueDate)) {
            status = LoanStatus.LATE;
        }
    }

    public void markReturned() {
        if (!status.canTransitionTo(LoanStatus.RETURNED))
            throw new IllegalStateException("Impossible de passer à RETURNED");
        status = LoanStatus.RETURNED;
    }

    public LoanStatus getStatus() { return status; }
    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return "Loan[" + book + " -> " + member + ", " + status + "]";
    }
}
