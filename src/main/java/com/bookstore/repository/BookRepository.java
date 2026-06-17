package com.bookstore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bookstore.entity.BookEntity;
@Repository
public interface BookRepository extends JpaRepository <BookEntity, Long>{
    
    List<BookEntity> findByTittleContainingIgnoreCase(String tittle);

    
    List<BookEntity> findByAuthorContainingIgnoreCase(String author);
}
