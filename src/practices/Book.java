package practices;

public class Book {

    public String title;
    public String author;
    public double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                '}';
    }
}

/*
Create a Book class
     - Fields:
       - title
       - author
       - price

     - Methods:
       - Constructor: sets the title, author, and price when a Book object is created
       - toString(): returns a readable string with the book details
 */
