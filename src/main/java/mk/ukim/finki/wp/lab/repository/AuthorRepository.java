package mk.ukim.finki.wp.lab.repository;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.service.impl.AuthorServiceImpl;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@DependsOn("dataHolder")
public class AuthorRepository {
    public static List<Author> authors = new ArrayList<>();

//    @PostConstruct
//    public void init() {
//        AuthorServiceImpl.add_authors(authors);
//
//        for(int i = 0; i < authors.size(); i++) {
//            DataHolder.books.get(i).setAuthor(authors.get(i));
//        }
//    }

    public List<Author> findAll() {
        return authors;
    }

    public Author findById(Long id) {
        return authors.stream().filter(author -> author.getId().equals(id)).findFirst().orElse(null);
    }
}
