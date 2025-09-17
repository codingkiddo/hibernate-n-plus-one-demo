package com.codingkiddo.hnplus1.service;

import com.codingkiddo.hnplus1.domain.Author;
import com.codingkiddo.hnplus1.repo.AuthorRepository;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.hibernate.stat.Statistics;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DemoService {

    private final AuthorRepository authorRepository;
    private final EntityManager em;

    public DemoService(AuthorRepository authorRepository, EntityManager em) {
        this.authorRepository = authorRepository;
        this.em = em;
    }

    public long getPreparedStatementsCount() {
        Statistics stats = em.unwrap(Session.class).getSessionFactory().getStatistics();
        return stats.getPrepareStatementCount();
    }

    @Transactional(readOnly = true)
    public int baselineNPlusOne() {
        List<Author> authors = authorRepository.findAll();
        // N+1 will trigger here
        return authors.stream().mapToInt(a -> a.getBooks().size()).sum();
    }

    @Transactional(readOnly = true)
    public int joinFetchFix() {
        List<Author> authors = authorRepository.findAllWithBooksJoinFetch();
        return authors.stream().mapToInt(a -> a.getBooks().size()).sum();
    }

    @Transactional(readOnly = true)
    public int entityGraphFix() {
        List<Author> authors = authorRepository.findAllWithBooksGraph();
        return authors.stream().mapToInt(a -> a.getBooks().size()).sum();
    }
}
