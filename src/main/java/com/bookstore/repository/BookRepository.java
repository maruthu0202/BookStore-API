package com.bookstore.repository;

import com.bookstore.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Page<Book> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<Book> findByAuthorsContainingIgnoreCase(String author, Pageable pageable);
    Page<Book> findByGenreIgnoreCase(String genre, Pageable pageable);
    Optional<Book> findByIsbn(String isbn);
}
