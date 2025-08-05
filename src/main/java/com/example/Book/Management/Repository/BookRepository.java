package com.example.Book.Management.Repository;

import com.example.Book.Management.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> { ; //book add krne ka jpa dhyan dega
    public Book findBookByTitle(String title);
}
