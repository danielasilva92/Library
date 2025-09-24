package model;

// Denna klassen repesenterar en författare
// hänger ihop med Book, bok --> författare
public class Author {
    private String name;

    //konstruktor
    public Author(String name) {
        this.name = name;
    }

    // Get och set metoder för att kunna läsa in och sätta namn
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() { // kunna skriva ut authorobjektet med endast namnet
        return name;
    }
}


