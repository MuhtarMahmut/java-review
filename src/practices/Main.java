package practices;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Book book1 = new Book("The Alchemist", "Paulo Coelho", 15.99);
        Book book2 = new Book("Atomic Habits", "James Clear", 18.5);
        Book book3 = new Book("Clean Code", "Robert C. Martin", 32.0);

        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
        //book3.price = -100;

       // System.out.println(book3.getTitle());
        //book3.price = 28.5;
       // book3.setPrice(-28.5);

        System.out.println("--------------------------------");

        ArrayList<Book> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);
        books.add(book3);
        books.add( new Book("Java Programming", "Kuzzat Altay", 25.86));

        System.out.println(books);

        System.out.println("-----------------------------");

        for (Book eachBook : books) {
            System.out.println(eachBook.getTitle() + " : $" + eachBook.getPrice());
        }



    }

}


/*
    {
      "title": "The Alchemist",
      "author": "Paulo Coelho",
      "price": 15.99
    },
    {
      "title": "Atomic Habits",
      "author": "James Clear",
      "price": 18.5
    },
    {
      "title": "Clean Code",
      "author": "Robert C. Martin",
      "price": 32.0
    }
 */