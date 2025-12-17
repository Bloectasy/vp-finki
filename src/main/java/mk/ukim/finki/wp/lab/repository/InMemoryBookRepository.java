package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Repository
public class InMemoryBookRepository implements BookRepository {

    @Override
    public List<Book> findAll() {
        return DataHolder.books;
    }

    @Override
    public List<Book> searchBooks(String text, Double rating) {
        return DataHolder.books.stream()
                .filter(a ->a.getTitle().toLowerCase().contains(text.toLowerCase()) && a.getAverageRating() >= rating)
                .collect(Collectors.toList());

    }

    @Override
    public List<Book> findAllByAuthor_Id(Long authorId) {
        return DataHolder.books.stream()
                .filter(book -> book.getAuthor() != null && book.getAuthor().getId().equals(authorId))
                .toList();
    }

    @Override
    public Book findBook(Long id) {
        return DataHolder.books.stream().filter(book -> book.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public Book add(String title, String genre, Double averageRating) {
        Book book = new Book(title, genre, averageRating);
        DataHolder.books.add(book);
        return book;
    }

    @Override
    public Book update(Long id, String title, String genre, Double averageRating, Author author) {
        Book book = DataHolder.books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (book == null)
            return null;

        book.setTitle(title);
        book.setGenre(genre);
        book.setAverageRating(averageRating);
        book.setAuthor(author);

        return book;
    }

    @Override
    public void delete(Long id) {
        DataHolder.books.removeIf(book -> book.getId().equals(id));
    }
}
