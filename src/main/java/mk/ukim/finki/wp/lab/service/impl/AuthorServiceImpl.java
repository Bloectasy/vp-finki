package mk.ukim.finki.wp.lab.service.impl;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.repository.AuthorRepositoryJpa;
import mk.ukim.finki.wp.lab.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepositoryJpa authorRepository;
    public static List<Author> authors = new ArrayList<>();

    public AuthorServiceImpl(AuthorRepositoryJpa authorRepository) {
        this.authorRepository = authorRepository;
    }

    @PostConstruct
    public void init() {
        add_authors(authors);
    }

    public static void add_authors(List<Author> authors) {
        authors.add(new Author("Evelyn", "Hart", "Canada", "Evelyn Hart is a Canadian novelist known for her atmospheric mystery stories set in small coastal towns."));
        authors.add(new Author("Marcus", "Levin", "Sweden", "Marcus Levin writes Scandinavian thrillers blending psychology and crime."));
        authors.add(new Author("Isabella", "Moreau", "France", "Isabella Moreau is a French historical fiction author fascinated by the secrets of 18th-century Paris."));
        authors.add(new Author("Caleb", "Donovan", "United States", "Caleb Donovan is an American science fiction writer focusing on post-human evolution and AI ethics."));
        authors.add(new Author("Nadia", "Petrova", "Bulgaria", "Nadia Petrova is a Bulgarian fantasy author inspired by Slavic folklore and mythology."));
        authors.add(new Author("Hiroshi", "Tanaka", "Japan", "Hiroshi Tanaka is a Japanese novelist who explores loneliness and identity in modern Tokyo."));
        authors.add(new Author("Amara", "Singh", "India", "Amara Singh is an Indian poet and author whose works center on love, loss, and cultural duality."));
        authors.add(new Author("Lucas", "Reinhardt", "Germany", "Lucas Reinhardt writes philosophical dramas exploring morality and human ambition."));
        authors.add(new Author("Sofia", "De Luca", "Italy", "Sofia De Luca is an Italian romance novelist known for her emotionally rich family sagas."));
        authors.add(new Author("Oliver", "Grant", "Australia", "Oliver Grant is an Australian adventure writer who combines humor and survival storytelling."));
    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }
}