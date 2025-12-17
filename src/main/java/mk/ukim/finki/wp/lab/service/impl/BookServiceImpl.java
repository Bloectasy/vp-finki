package mk.ukim.finki.wp.lab.service.impl;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.repository.AuthorRepository;
import mk.ukim.finki.wp.lab.repository.AuthorRepositoryJpa;
import mk.ukim.finki.wp.lab.repository.BookRepositoryJpa;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepositoryJpa bookRepository;
    private final AuthorRepositoryJpa authorRepository;

    public BookServiceImpl(BookRepositoryJpa bookRepository, AuthorRepositoryJpa authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public List<Book> listAll() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> searchBooks(String text, Double rating) {
        return bookRepository.findAll().stream()
                .filter(a ->a.getTitle().toLowerCase().contains(text.toLowerCase()) && a.getAverageRating() >= rating)
                .collect(Collectors.toList());
    }

    @Override
    public Book findBook(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public Book add(String title, String genre, Double averageRating, Long authorId) {
        Author author = authorRepository.findById(authorId).orElse(null);
        Book book = new Book();
        book.setTitle(title);
        book.setGenre(genre);
        book.setAverageRating(averageRating);
        book.setAuthor(author);

        return bookRepository.save(book);
    }

    @Override
    public List<Book> findBooksByAuthorId(Long authorId) {
        return bookRepository.findAllByAuthor_Id(authorId);
    }

    @Override
    public Book update(Long id, String title, String genre, Double averageRating, Long authorId) {
        Author author = authorRepository.findById(authorId).orElse(null);
        Book book = bookRepository.findById(id).orElse(null);
        book.setTitle(title);
        book.setGenre(genre);
        book.setAverageRating(averageRating);
        book.setAuthor(author);

        return bookRepository.save(book);
    }



    @Override
    public void delete(Long id) {
        bookRepository.delete(findBook(id));
    }
}