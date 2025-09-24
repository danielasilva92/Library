package model;

// Book klass representerar en bok i biblan
// hänger ihop med Loan för att se vilka böcker som lånats
//ochLibraryUI visar listan på själva bokobjektet

class Book { // privata attributer
    private String title;
    private String isbn;
    private Author author;

    //konstruktor
    public Book(String title, String isbn, Author author) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
    }

    // get och set metoder
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public String toString() { // skriver en "snyggare" information om boken
        return title + " av " + author + " (ISBN: " + isbn + ")";
    }
}