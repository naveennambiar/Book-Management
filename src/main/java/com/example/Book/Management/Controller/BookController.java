package com.example.Book.Management.Controller;

import com.example.Book.Management.Entity.Book;
import com.example.Book.Management.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/book/v1")
public class BookController {
    private final BookService bookService;
    @Autowired //constructor injection
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.ok(savedBook);

    }
    @GetMapping("/getBookByName/{bookName}")
    public ResponseEntity<Book> getBookByName(@PathVariable(name="bookName") String name){
        final Book bookBYName = bookService.getBookByName(name);
        return ResponseEntity.ok(bookBYName);
    }
    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book ){
        Book updatedBook = bookService.updateBook(book);
        return ResponseEntity.ok(updatedBook);
    }
    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Book> deletebook(@PathVariable Integer id){
        bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/downloadExcel")
    public ResponseEntity<InputStreamResource> downloadExcel(){
        ByteArrayInputStream inputStream = bookService.downloadExcel();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=book.xlsx");

        return  ResponseEntity.ok().headers(headers).contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")).body(new InputStreamResource(inputStream));
    }

}
