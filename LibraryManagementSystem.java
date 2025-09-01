public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("--- Sistema de Gerenciamento de Biblioteca ---");

        Book book = new Book("O Senhor dos Anéis", "J.R.R. Tolkien", 1954, "Fantasia");
        Magazine magazine = new Magazine("National Geographic", "Vários Autores", 2023, 150);
        DigitalMedia digitalMedia = new DigitalMedia("A Viagem de Chihiro", "Hayao Miyazaki", 2001, "MP4");

        System.out.println("\n--- Demonstrando Polimorfismo ---");
        LibraryItem item1 = book;
        LibraryItem item2 = magazine;
        LibraryItem item3 = digitalMedia;

        item1.displayInfo();
        item2.displayInfo();
        item3.displayInfo();

        System.out.println("\n--- Ações Comuns (Herança e Interfaces) ---");
        item1.borrow();
        item2.borrow();
        item3.borrow();

        System.out.println("\n--- Devolvendo os itens ---");
        item1.returnItem();
        item2.returnItem();
        item3.returnItem();

        System.out.println("\n--- Ações Específicas de cada tipo de Item ---");
        book.readSample();
        magazine.flipPages();
        digitalMedia.play();
        
        System.out.println("\n--- Fim da demonstração ---");
    }
}