public class TestLibrary {
    public static void main(String[] args) {
        Isbn isbn = new Isbn("9782070368228");
        Email email = new Email("zourdanekhadija@gamil.com");

        Book book = new Book(isbn, "la boite a merveille", "ahmad sefrioui", 1954);
        Member member = new Member("M01", "Khadija Zourdane", email, java.time.LocalDate.now());

        Library lib = new Library();
        lib.addBook(book);
        lib.registerMember(member);
        lib.loanBook(book, member);

        lib.getCurrentLoans().forEach(System.out::println);
    }
}
