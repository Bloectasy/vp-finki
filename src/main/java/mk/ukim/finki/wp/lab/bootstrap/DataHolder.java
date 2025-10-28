package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Book> books = new ArrayList<>();
    public static List<BookReservation> reservations = new ArrayList<>();

    @PostConstruct
    public void init() {
        books.add(new Book("The Silent Patient", "Thriller", 4.1));
        books.add(new Book("Educated", "Memoir", 4.5));
        books.add(new Book("Project Hail Mary", "Science Fiction", 4.6));
        books.add(new Book("Circe", "Fantasy", 4.3));
        books.add(new Book("Atomic Habits", "Self-help", 4.8));
        books.add(new Book("The Midnight Library", "Fiction", 4.2));
        books.add(new Book("Where the Crawdads Sing", "Mystery", 4.4));
        books.add(new Book("Sapiens", "History", 4.7));
        books.add(new Book("Normal People", "Romance", 4.0));
        books.add(new Book("Becoming", "Autobiography", 4.9));
    }
}
