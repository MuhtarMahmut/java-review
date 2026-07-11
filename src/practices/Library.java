package practices;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private String libraryName;
    private List<Book> books;

    public Library(String libraryName) {
        setLibraryName(libraryName);
        books = new ArrayList<>();
    }

    public String getLibraryName() {
        return libraryName;
    }

    public void setLibraryName(String libraryName) {

        if (libraryName == null || libraryName.isBlank()) {
            System.err.println("Library name cannot be empty.");
            System.exit(1);
        }

        this.libraryName = libraryName;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayAllBooks() {

        System.out.println("Books in " + libraryName + ":");

        for (Book eachBook : books) {
            System.out.println(eachBook);
        }
    }

    public Book searchBookByTitle(String title) {

        for (Book eachBook : books) {

            if (eachBook.getTitle().equalsIgnoreCase(title)) {
                return eachBook;
            }
        }

        return null;
    }
}