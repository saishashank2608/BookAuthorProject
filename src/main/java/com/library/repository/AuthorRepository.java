package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Find authors by nationality
    List<Author> findByNationality(String nationality);

    // Find author by name (case-insensitive)
    Optional<Author> findByNameIgnoreCase(String name);

    // Custom JPQL query: find authors who have written at least one book
    @Query("SELECT DISTINCT a FROM Author a JOIN a.books b")
    List<Author> findAuthorsWithBooks();

    // Find authors by name containing keyword
    List<Author> findByNameContainingIgnoreCase(String keyword);
}
