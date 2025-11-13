import java.util.Objects;

public final class Book {
    private final Isbn isbn;
    private final String title;
    private final String author;
    private final int publicationYear;

    public Book(Isbn isbn, String title, String author, int publicationYear) {
        if (isbn == null) throw new IllegalArgumentException("ISBN obligatoire");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Titre obligatoire");
        if (author == null || author.isBlank()) throw new IllegalArgumentException("Auteur obligatoire");
        if (publicationYear < 1400 || publicationYear > java.time.Year.now().getValue())
            throw new IllegalArgumentException("Année de publication invalide");

        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public Isbn getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book b)) return false;
        return isbn.equals(b.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Book[" + title + " by " + author + ", " + publicationYear + "]";
    }
}
