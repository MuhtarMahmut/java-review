package practices;

public class Main {

    public static void main(String[] args) {

        Library cityLibrary = new Library("City Library");
        Library schoolLibrary = new Library("School Library");

        cityLibrary.addBook(new Book("The Alchemist", "Paulo Coelho", 15.99));
        cityLibrary.addBook(new Book("Atomic Habits", "James Clear", 18.50));
        cityLibrary.addBook(new Book("Clean Code", "Robert C. Martin", 32.00));
        cityLibrary.addBook(new Book("The Hobbit", "J.R.R. Tolkien", 19.99));
        cityLibrary.addBook(new Book("1984", "George Orwell", 14.50));

        schoolLibrary.addBook(new Book("Java Programming", "Kuzzat Altay", 25.86));
        schoolLibrary.addBook(new Book("Introduction to Biology", "Jane Smith", 29.99));
        schoolLibrary.addBook(new Book("Basic Mathematics", "John Miller", 21.50));
        schoolLibrary.addBook(new Book("World History", "Mary Johnson", 27.75));
        schoolLibrary.addBook(new Book("English Grammar", "David Brown", 17.99));

        cityLibrary.displayAllBooks();

        System.out.println("----------------------------");

        schoolLibrary.displayAllBooks();

        System.out.println("----------------------------");

        Book cityBook = cityLibrary.searchBookByTitle("Atomic Habits");

        if (cityBook != null) {
            System.out.println("Book found in City Library:");
            System.out.println(cityBook);
        } else {
            System.out.println("Book not found in City Library.");
        }

        System.out.println("----------------------------");

        Book schoolBook = schoolLibrary.searchBookByTitle("Java Programming");

        if (schoolBook != null) {
            System.out.println("Book found in School Library:");
            System.out.println(schoolBook);
        } else {
            System.out.println("Book not found in School Library.");
        }
    }
}