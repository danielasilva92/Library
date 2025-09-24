package model;

import java.util.ArrayList;
import java.util.List;

//Borrower klass representerar en låntagare
//loan-objektet kopplar Borrower till en Book
//LibraryUI använder Borrower för inloggning samt att visa deras lån av böcker

//lägger till privata attributer
class Borrower {
    private String username;
    private String password;
    private String name;
    private List<Loan> loans = new ArrayList<>(); /* Denna listan gör det möjligt att
     spåra alla lån per användare*/

    //Konstruktor
    public Borrower(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    // lägger till getter till attritubterna
    public String getUsername() {
        return username;
    }

    // Denna kontrollerar lösenordet
    public boolean checkPassword(String password) {// jämför användarens input med lösenordet
        return this.password.equals(password);
    }

//    public void setUsername(String username) {
//        this.username = username;
//    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public List<Loan> getLoans() { // listan med alla lån som användaren har
        return loans;
    }

    //lägger till ett nytt lån till listan för användaren
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", name, username);

    }

    // fick lite hjälp av chatgtp här, fastnade och kom ingenstans ;P
    // Extra metod för att visa lån-information
    public String toStringWithLoans() {
        StringBuilder sb = new StringBuilder();// skapar en ny stringbuilder objekt som används för att bygga upp en sträng
        //detta är bra att använda om man ska sätta ihop flera strängar
        sb.append(toString()).append(" - "); // anropar tostring och lägger till skiljetecken
        //append(" - "); Den ändrar själva StringBuilder-objektet istället för att skapa en ny sträng varje gång,
        // vilket gör den mer effektiv än att använda + för strängar i en loop eller många operationer

        if (loans.isEmpty()) {
            sb.append("Inga aktiva lån");
        } else {
            sb.append(loans.size()).append(" aktiva lån");
        }

        return sb.toString();
    }
}

