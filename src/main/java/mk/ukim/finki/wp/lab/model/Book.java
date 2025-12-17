package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@Entity
@NoArgsConstructor
@Data
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    String genre;
    double averageRating;
    @ManyToOne
    Author author;

    public Book(String title, String genre, double averageRating) {
        this.averageRating = averageRating;
        this.genre = genre;
        this.title = title;
    }
}
