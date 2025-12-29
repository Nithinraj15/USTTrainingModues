package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("select b from Book b where lower(b.title) like lower(concat('%',:root,'%'))")
    List<Book> findBooksByTitleContaining(@Param("root") String root);

    @Query("select b.title, a.name from Book b join b.author a where b.genre = :genre")
    List<Book> findBookTitlesAndAuthorsByGenre(@Param("genre") String genre);

    public long  countBooksPublishedAfter(int year){
        return "";
    }
}
