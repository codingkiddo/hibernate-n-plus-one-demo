package com.codingkiddo.hnplus1.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.codingkiddo.hnplus1.domain.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Baseline findAll() inherited (will cause N+1 if books are accessed later)

    // Fix #1: JOIN FETCH
    @Query("""
      select distinct a from Author a
      left join fetch a.books
    """)
    List<Author> findAllWithBooksJoinFetch();

    // Fix #2: ENTITY GRAPH
    @EntityGraph(attributePaths = {"books"})
    @Query("select a from Author a")
    List<Author> findAllWithBooksGraph();

    // IDs-first pagination helper (not used directly in tests, but provided)
    @Query("select a.id from Author a where a.name like concat(:prefix, '%')")
    Page<Long> pageIdsByNamePrefix(@Param("prefix") String prefix, org.springframework.data.domain.Pageable pageable);

    @Query("""
      select distinct a from Author a
      left join fetch a.books
      where a.id in :ids
    """)
    List<Author> fetchGraphByIds(@Param("ids") List<Long> ids);
}
