package com.example.Book.Management.Service;

import com.example.Book.Management.Entity.Book;
import com.example.Book.Management.Repository.BookRepository;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class BookService {

    @Autowired //field injection
    BookRepository bookRepository;
    public Book addBook(Book book){
        return bookRepository.save(book);
    }

    public Book getBookByName(String name) {
        return bookRepository.findBookByTitle(name);
    }
    public Book updateBook(Book book){
        return bookRepository.save(book);
    }

    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }
    public List<Book> getAllBook() {
        return bookRepository.findAll();
    }

    public ByteArrayInputStream downloadExcel(){
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("book details");

            Row headerRow= sheet.createRow(0);
            headerRow.createCell(0).setCellValue("id");
            headerRow.createCell(1).setCellValue("title");
            headerRow.createCell(2).setCellValue("author");
            headerRow.createCell(3).setCellValue("genre");

            int rowIn = 1;

            for(Book book : getAllBook()){
                Row row = sheet.createRow(rowIn++);
                row.createCell(0).setCellValue(book.getId());
                row.createCell(1).setCellValue(book.getTitle());
                row.createCell(2).setCellValue(book.getAuthor());
                row.createCell(3).setCellValue(book.getGenre());

            }
            workbook.write(outputStream); // sara ka sara data ab out m chla jayega isse.

            return new ByteArrayInputStream(outputStream.toByteArray()); //You Can't Return ByteArrayOutputStream Directly
            //out.toByteArray() ➤ Converts output stream content to byte[]
            //new ByteArrayInputStream(...) ➤ Wraps that byte array in an input stream

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

