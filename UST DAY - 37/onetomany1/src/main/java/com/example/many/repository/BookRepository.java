package com.example.many.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.many.model.Book;

public interface BookRepository extends JpaRepository<Book, Long>{
    List<Book> findByTitleOrIsbn(String title, String isbn);
    List<Book> findByIdBetween(int start, int end);
}
