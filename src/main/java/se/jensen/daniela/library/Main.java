package se.jensen.daniela.library;

import model.LibraryUI;
import model.Lists;

// Main klass kör hela programmet
public class Main {
    public static void main(String[] args) {
        // Skapar "backend (Lists, med all testdata)
        Lists libraryService = new Lists();

        // Skapar frontend (UI = användargränssnitt) och startar programmet
        LibraryUI ui = new LibraryUI(libraryService); // huvudloppen körs här
        ui.start();
    }
}