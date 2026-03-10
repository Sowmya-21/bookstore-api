package com.bookstore.bookstoreapi.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.bookstore.bookstoreapi.model.Book;
import com.bookstore.bookstoreapi.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository){
        this.repository = repository;
    }

    public List<Book> getAllBooks(){
        return repository.findAll();
    }

    public List<Book> searchBooks(String title){
        return repository.findByTitleContainingIgnoreCase(title);
    }

    public Book updateBook(Long id, Book book){

        Book existing = repository.findById(id).orElse(null);

        if(existing != null){
            existing.setTitle(book.getTitle());
            existing.setAuthor(book.getAuthor());
            existing.setGenre(book.getGenre());
            existing.setPrice(book.getPrice());
            existing.setDescription(book.getDescription());
            existing.setStockQuantity(book.getStockQuantity());
        }

        return repository.save(existing);
    }

    public Page<Book> getBooks(Pageable pageable){
        return repository.findAll(pageable);
    }

    public Book addBook(Book book){
        return repository.save(book);
    }

    public Book getBookById(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deleteBook(Long id){
        repository.deleteById(id);
    }
}