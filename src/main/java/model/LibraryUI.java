package model;

import java.util.List;
import java.util.Scanner;

// detta är vår FRONTEND!!! och ansvarar för ALLL användarinteraktion ;P
// hänger ihop med lists, Borrower, Loan och Book

//privata attributer
public class LibraryUI {
    private Scanner scanner;
    private Lists libraryService; // referens till affärslogiken

    //konstruktor
    public LibraryUI(Lists libraryService) {
        this.libraryService = libraryService;
        this.scanner = new Scanner(System.in);
    }

    //Startar hela UI
    // Startar programmet och välkomnar användaren med fancy text
    //hanterar inlogg & session

    //startar applikationen =D
    public void start() {
        displayMagicalBookWelcome(); // anropar välkomsboken visas här
        printWelcomeMessage();

        boolean running = true; //huvudloopen
        while (running) {
            Borrower currentBorrower = handleLogin();
            if (currentBorrower == null) {
                System.out.println("\n🔹 Avslutar programmet... Ha en magisk dag! ✨");
                running = false;
                continue;
            }
            showLoginWelcomeScreen(currentBorrower);

            handleUserSession(currentBorrower);// startar session för inloggad användare
        }
        showExitScreen();// AVSLUTNINGSSKÄRM
        showLogoutScreen();// AVSLUTNINGSSKÄRM

        scanner.close();
    }

//======================================HUVUDSKÄRM===============================================

    // skriver ut vår fancy välkomtext;P;P;P;P
    private void displayMagicalBookWelcome() {
        final String CYAN = "\u001B[36m";
        final String MAGENTA = "\u001B[35m";
        final String YELLOW = "\u001B[33m";
        final String RESET = "\u001B[0m";

        // --- Magisk bok ---
        String book =
                "                               _______________________________\n" +
                        "                              /                              /|\n" +
                        "                             /        ✨ MAGICAL BOOKS ✨      / |\n" +
                        "                            /  📚 Utforska, låna och läs!     /  |\n" +
                        "                           /________________________________/   |\n" +
                        "                          |                                |   |\n" +
                        "                          |   ⚡ Sidor fyllda med magi! ⚡    |   |\n" +
                        "                          |                                |   |\n" +
                        "                          |   _________________________    |   |\n" +
                        "                          |  /                       /|   |   |\n" +
                        "                          | /                       / |   |   |\n" +
                        "                          |/_______________________/  |   |   |\n" +
                        "                          |                           |   |  /\n" +
                        "                          |   📖 Äventyr väntar på dig!  |  | /\n" +
                        "                          |                           |  |/\n" +
                        "                          |___________________________| /\n" +
                        "                         /                           /|\n" +
                        "                        /                           / |\n" +
                        "                       /___________________________/  |\n" +
                        "                      |                             |  |\n" +
                        "                      |   📚 Ditt bibliotek väntar!  |  |\n" +
                        "                      |   Hitta nya äventyr varje dag|  |\n" +
                        "                      |                             |  |\n" +
                        "                      |   ✨ Sidor fulla med berättelser ✨ |  |\n" +
                        "                      |_____________________________|/\n" +
                        "                     /                             /|\n" +
                        "                    /                             / |\n" +
                        "                   /_____________________________/  |\n" +
                        "                  |                             |  |\n" +
                        "                  |   Låna böcker, upptäck magi! |  |\n" +
                        "                  |   Ditt äventyr börjar här!   |  |\n" +
                        "                  |_____________________________|/\n" +
                        "              ✨ Välkommen till Magical Books! ✨\n";

        System.out.println(CYAN + book + RESET);

        // --- Nedåtpilar som pekar mot inloggning ---
        System.out.println(MAGENTA + "↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓" + RESET);
    }


    //===============================INLOGGNINGSSKÄÄÄRM=========================================================

    // Hanterar inloggning av användaren
    // anropar authenticate
    // returnerar låntagare om inloggningen är korrekt, annars loopar den tills inmatning stämmer
    private Borrower handleLogin() { //Grafisk inloggningsmeny i konsolen (med färger och ASCII-konst).
        //Här definieras ANSI-färgkoder för konsolutskrifter.
        final String CYAN = "\u001B[36m"; // detta "\u001b[36m";" är är en escape-sekvens för ANSI-färger i terminalen.
        final String MAGENTA = "\u001B[35m"; // u001B är hex-koden för ASCII 27 (escape-tecknet).Unicode-tecknet för Escape (ESC)
        final String YELLOW = "\u001B[33m";// själva [33m är styrkoden, 33 är i detta fall gul och m markerar att det är textformat
        final String RESET = "\u001B[0m"; // RESET ÅTERSTÄLLER färgen till standard
        // RESET är inte nödvändingt men rekomenderat, utan reset stannar färgen kvar i konsolen.
        //tills man återställer med [u001B[0m], och konsolen kan därav bli svårläst. därav RESET

        System.out.println("\n");
        System.out.println(CYAN + "  ╔══════════════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + "  ║               🔐 INLOGGNING 🔑                   ║" + RESET);
        System.out.println(CYAN + "  ╠═══════════════════════════════════════════════════╣" + RESET);
        System.out.println(CYAN + "  ║ 📚 Logga in för att få tillgång till biblioteket  ║" + RESET);
        System.out.println(CYAN + "  ║       och börja ditt magiska äventyr! ✨          ║" + RESET);
        System.out.println(CYAN + "  ╠═══════════════════════════════════════════════════╣" + RESET);
        System.out.println(CYAN + "  ║                                                   ║" + RESET);
        System.out.println(CYAN + "  ║   Skriv 'exit' för att avsluta programmet 📖      ║" + RESET);
        System.out.println(CYAN + "  ╚═══════════════════════════════════════════════════╝" + RESET);

        System.out.println(YELLOW + "\n🌟 Logga in med ditt användarnamn och lösenord 🌟\n" + RESET);
        System.out.println(YELLOW + "🧝‍♂️ Låna böcker, upptäck magi och läs fantastiska berättelser! 🧝‍♀️\n" + RESET);

        // Nedåtpilar för att leda användaren
        System.out.println(MAGENTA + "↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓" + RESET);

        System.out.print("👤 ANVÄNDARNAMN: ");
        String username = scanner.nextLine();

        if (username.equalsIgnoreCase("exit")) {
            return null;
        }

        System.out.print("🔑 LÖSENORD: ");
        String password = scanner.nextLine();

        Borrower borrower = libraryService.authenticate(username, password);
        if (borrower == null) {
            System.out.println("❌ Fel användarnamn eller lösenord!");
            return handleLogin(); // om inloggingen misslyckas, loopar den igen
        }

        return borrower;

    }

    private void printWelcomeMessage() {
        System.out.println("\n╔═════════════════════════════════════╗");
        System.out.println("║        📚 MAGICAL BOOKS 📚           ║");
        System.out.println("╠═══════════════════════════════════════╣");
        System.out.println("║ Här kan du:                           ║");
        System.out.println("║   - Utforska vårt bibliotek 📖        ║");
        System.out.println("║   - Låna böcker 📝                    ║");
        System.out.println("║   - Se dina lån 📜                    ║");
        System.out.println("║   - Logga ut när du vill 🚪           ║");
        System.out.println("╚═══════════════════════════════════════╝\n");

    }

    // ===================== INLOGGNINGS-SKÄRM =====================
    private void showLoginWelcomeScreen(Borrower borrower) {
        System.out.println("\n");
        System.out.println("      ____________________________________");
        System.out.println("     /                                    /|");
        System.out.println("    /   ✨ Välkommen tillbaka, " + borrower.getName() + "! ✨    / |");
        System.out.println("   /____________________________________/  |");
        System.out.println("   |                                    |  |");
        System.out.println("   |   📖 Biblioteket väntar på dig!    |  |");
        System.out.println("   |   Utforska, låna och läs nya äventyr |  |");
        System.out.println("   |                                    |  |");
        System.out.println("   |   📚 Låt magin börja!             |  /");
        System.out.println("   |____________________________________|/");
        System.out.println("\n");
    }


//======================================HUVUDMENY========================================================

    // Hantera inloggad användares session
    private void handleUserSession(Borrower borrower) {
        boolean loggedIn = true;

        while (loggedIn) { // sessions loop
            displayMainMenu(borrower); // visar menyn
            String choice = scanner.nextLine();

            switch (choice) { // hanterar valet
                case "1":
                    showAllBooks();
                    break;
                case "2":
                    handleBorrowBook(borrower);
                    break;
                case "3":
                    showAllActiveLoans();
                    break;
                case "4":
                    showUserLoans(borrower);
                    break;
                case "5":
                    System.out.println("\n🚪 Du loggades ut. Välkommen tillbaka!");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("❌ Ogiltigt val. Försök igen.");
            }
        }
    }


    //Skriver ut meny val 1-5
    private void displayMainMenu(Borrower borrower) {
        final String CYAN = "\u001B[36m";
        final String YELLOW = "\u001B[33m";
        final String MAGENTA = "\u001B[35m";
        System.out.println(CYAN + "\n╔═════════════ MAGICAL BOOKS MENU ═════════════╗" + "\u001B[0m");
        System.out.println(MAGENTA + "📖 1. Visa alla böcker");
        System.out.println("✨ 2. Låna en bok");
        System.out.println("📜 3. Visa alla aktiva lån");
        System.out.println("🧑‍💻 4. Visa mina lån");
        System.out.println("🚪 5. Logga ut" + "\u001B[0m");
        System.out.println(CYAN + "═══════════════════════════════════════════════" + "\u001B[0m");

        System.out.print(YELLOW + "Ditt val, " + borrower.getName() + ": " + "\u001B[0m");
    }


    //===============================VISAR BÖCKER=========================================================
    // visar om boken är utlånad/tillgänglig
    //hämtar alla böcker via libraryservice,getallbooks
    private void showAllBooks() {
        final String GREEN = "\u001B[32m";
        final String RED = "\u001B[31m";
        final String RESET = "\u001B[0m";

        System.out.println("\n📚 Alla böcker i biblioteket:");
        var books = libraryService.getAllBooks(); // hämtar alla lån från service

        for (int i = 0; i < books.size(); i++) { // visar böckernas titel och status i konsolen
            String status = libraryService.isBookAvailable(books.get(i)) ? GREEN + "✅ Tillgänglig" + RESET
                    : RED + "❌ Utlånad" + RESET;
            System.out.println(" " + (i + 1) + ". " + books.get(i) + " - " + status);
        }
        System.out.println("────────────────────────────");
    }
//=================================LÅNA BOK===========================================================
    // frågar vilken bok man vill låna
    //kontrollerar tillgänglighet med libraryService.isBookAvailable och skapar lån med libraryService.borrowBook
    // lägger in en try-catch för att hantera fel

    private void handleBorrowBook(Borrower borrower) {
        List<Book> books = libraryService.getAllBooks();
        System.out.println("\nVilken bok vill du låna? (ange nummer)");
        showAllBooks(); // återanvänder metoden istället för att skriva ut böcker igen

        //Index-validering för att undvika IndexOutOfBoundsException
        //try&catch för att fånga fel
        //Affärslogik-validering genom service-lagret
        try {
            int bookChoice = Integer.parseInt(scanner.nextLine()) - 1; // konverta till array index
            if (bookChoice < 0 || bookChoice >= books.size()) { // validera index
                System.out.println("❌ Ogiltigt val. Försök igen.");
                return; // försök igen
            }

            Book chosenBook = books.get(bookChoice); // hämtar vald bok
            if (libraryService.borrowBook(borrower, chosenBook)) { // försöker låna
                System.out.println("✅ Du har lånat: " + chosenBook.getTitle());
                showBookReward();
            } else {
                System.out.println("❌ Boken är redan utlånad. Välj en annan bok.");
            }

        } catch (NumberFormatException e) { // fångar fel input
            System.out.println("❌ Skriv ett giltigt nummer!");
        }
    }

    // ==================================== ASCII-BOK ======================================================
    private void showBookReward() {
        System.out.println("\n");
        System.out.println("        📖✨ En ny bok öppnas i dina händer... ✨📖");
        System.out.println("        ________________________________________");
        System.out.println("       /                                       /|");
        System.out.println("      /         ✨ DITT ÄVENTYR BÖRJAR! ✨      / |");
        System.out.println("     /_______________________________________ /  |");
        System.out.println("    |                                        |   |");
        System.out.println("    |   \"Varje sida bär på en ny värld...\"   |   |");
        System.out.println("    |                                        |   |");
        System.out.println("    |   📚 Läs och upptäck det magiska!      |   |");
        System.out.println("    |________________________________________|  /");
        System.out.println("    |________________________________________|/");
        System.out.println("\n");
    }


    //========================================VISAR ALLA LÅNEN==========================================
    // visar alla aktiva lån
    private void showAllActiveLoans() {
        System.out.println("\n📜 ─── Alla aktiva lån ─── 📜");
        List<model.Loan> loans = libraryService.getAllLoans();
        if (loans.isEmpty()) {
            System.out.println("Inga lån just nu.");
        } else {
            for (Loan loan : loans) {
                System.out.println(loan);
            }
            System.out.println("────────────────────────────");
        }
    }
//===============================VISAR DINA LÅN=========================================================

    // visar lån som tillhör den inloggade låntagaren
    private void showUserLoans(Borrower borrower) {
        final String CYAN = "\u001B[36m";
        final String GREEN = "\u001B[32m";
        final String RESET = "\u001B[0m";

        var loans = borrower.getLoans();

        System.out.println(CYAN + "\n╔══════════════ Dina Aktiva Lån ══════════════╗" + RESET);

        if (loans.isEmpty()) {
            System.out.println(" Du har inga lån just nu.");
        } else {
            for (Loan loan : loans) {
                System.out.println(" • " + GREEN + loan + RESET);
            }
        }

        System.out.println(CYAN + "═══════════════════════════════════════════════" + RESET);

    }// ====================================== UTLOGGNING ==========================================

    private void showLogoutScreen() {
        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println("                 📚📚📚 BOKREGN 📚📚📚              ");
        System.out.println("==================================================");
        System.out.println("   📖   📚     📘    📕     📗    📙   📖    📚");
        System.out.println("       📚       📖   📘       📗    📙    📕");
        System.out.println("   📕     📗     📚      📘    📖     📙   📚");
        System.out.println("       📘     📖     📚    📕      📗   📙");
        System.out.println("   📚     📖    📘      📙     📕     📗   📚");
        System.out.println("==================================================");
        System.out.println(" ✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨");
        System.out.println("==================================================");
        System.out.println("\n");
    }

    private void showExitScreen() {
        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║            ✨ TACK FÖR ATT DU ANVÄNDE ✨           ║");
        System.out.println("║                                                  ║");
        System.out.println("║              📚  MAGICAL BOOKS 📚                 ║");
        System.out.println("║                                                  ║");
        System.out.println("║   Vi hoppas du hittade inspiration och magi.     ║");
        System.out.println("║   Kom snart tillbaka för fler äventyr! ✨         ║");
        System.out.println("║                                                  ║");
        System.out.println("║            👋 Ha en fantastisk dag!              ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println("\n");
    }

}
