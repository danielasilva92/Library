package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//Loan klass representerar utlåning av böcker, samt kopplar böckerna till låntagare
//Borrower objektet spara loan i loans-listan
//LibraryUI visar listan för alla låntagare


class Loan {
    //private attributer
    private LocalDateTime loanDate; //
    private Borrower borrower;
    private Book book;

    public Loan(Borrower borrower, Book book) {
        this.borrower = borrower;
        this.book = book;
        this.loanDate = LocalDateTime.now();
    }

    public LocalDateTime getLoanDate() {
        return loanDate;
    }

//    public void setLoanDate(LocalDateTime loanDate) {
//        this.loanDate = loanDate;
//    }

    public Borrower getBorrower() {
        return borrower;
    }

    public String getFormattedLoanDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return loanDate.format(formatter);
    }

//    public void setBorrower(Borrower borrower) {
//        this.borrower = borrower;
//    }

    public Book getBook() {
        return book;
    }

//    public void setBook(Book book) {
//        this.book = book;
//    }

    @Override
    public String toString() { // Skriver ut vem som lånade vilken bok och tidpunkten
        return String.format("%s lånade \"%s\" (ISBN: %s) den %s",
                borrower.getName(),
                book.getTitle(),
                book.getIsbn(),
                loanDate.getYear() + "-" + loanDate.getMonthValue() + "-" + loanDate.getDayOfMonth() +
                        getFormattedLoanDate());

    }
}
