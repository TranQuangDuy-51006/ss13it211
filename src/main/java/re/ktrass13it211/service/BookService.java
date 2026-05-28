package re.ktrass13it211.service;

import re.ktrass13it211.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book createBook(Book book);
    Book updateBook(Long id, Book book);
    Book patchBook(Long id, Book partial);
    void deleteBook(Long id);
}