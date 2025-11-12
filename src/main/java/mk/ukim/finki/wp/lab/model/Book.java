package mk.ukim.finki.wp.lab.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter @AllArgsConstructor
public class Book {
    Long id;
    String title;
    String genre;
    double averageRating;
    Author author;

    public Book(String title, String genre, double averageRating) {
        this.id = (long) (Math.random() * 10000);
        this.averageRating = averageRating;
        this.genre = genre;
        this.title = title;
    }
}
