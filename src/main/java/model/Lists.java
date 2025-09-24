package model;

import java.util.ArrayList;
import java.util.List;

// Hanterar all affärslogik för biblioteket, som lån av böcker, kollar tillgänglighet,inloggning, samt listar allt
//LibraryUI använder lists för all logik, detta är en separation mellan UI och backend

// privata attributer
public class Lists {
    private List<Book> books;// alla böcker i biblan
    private List<Author> authors;// alla författare
    private List<Borrower> borrowers;// alla låntagare
    private List<Loan> loans;// alla aktiva lån

    //konstruktor
    public Lists() {
        this.books = new ArrayList<>();
        this.authors = new ArrayList<>();
        this.borrowers = new ArrayList<>();
        this.loans = new ArrayList<>();
        initializeTestData(); // skapar testdata,slipper vi göra allt manuellt
    }

    // Metod för att låna en bok
    public boolean borrowBook(Borrower borrower, Book book) {
        // lägger in en ifsats för att kunna låna en bok
        if (isBookAvailable(book)) { //kollar om boken en tillgänglig
            Loan newLoan = new Loan(borrower, book); // skapar ett nytt lån
            loans.add(newLoan); // lägg till i systemet lånlista
            borrower.addLoan(newLoan);// lägg till användarens lista
            return true; // lånet lyckades
        }
        return false; // boken är utlånad
    }

    // Kontrollera om boken är tillgänglig
    //gör listan till en stream istället för att ha en massa ifsatser
    // går snabbare att filtera data, och hitta specifika element

    public boolean isBookAvailable(Book book) { // går igenom alla lån
        return loans.stream().noneMatch(loan -> loan.getBook().equals(book));// ingen har den valda boken
    }

    // bekräftar användare
    public Borrower authenticate(String username, String password) {
        return borrowers.stream()
                .filter(b -> b.getUsername().equals(username) && b.checkPassword(password))
                .findFirst()
                .orElse(null);
    }

    // Getters
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public List<model.Loan> getAllLoans() {
        return new ArrayList<>(loans);
    }

    public List<Borrower> getAllBorrowers() {
        return new ArrayList<>(borrowers);
    }

    // Privat metod för testdata
    //skapa gärna en inlogg för er som inte är listade
    private void initializeTestData() {
        // Skapa författare
        authors.add(new Author("Rebecca Yarros"));
        authors.add(new Author("Sarah J. Maas"));
        authors.add(new Author("Stephanie Garber"));
        authors.add(new Author("George R.R. Martin"));
        authors.add(new Author("J.K. Rowling"));

        // Skapa böcker
        books.add(new Book("Fourth Wing", "128-441-29-698412-4", authors.get(0)));
        books.add(new Book("A Court of Mist and Fury", "128-455-7909-123-1", authors.get(1)));
        books.add(new Book("Once Upon a Broken Heart", "128-951-1-234567-8", authors.get(2)));
        books.add(new Book("A Game of Thrones", "128-941-1-94545654-3", authors.get(3)));
        books.add(new Book("Harry Potter", "128-91-0-036345-6", authors.get(4)));

        // Skapa låntagare
        borrowers.add(new Borrower("DaniSiv", "losen123", "Daniela Silva"));
        borrowers.add(new Borrower("SimFar", "hejhej12", "Simeon Farkas"));
        borrowers.add(new Borrower("Sandra", "hejda69", "Sandra Snygging"));
    }
}
