package re.ktrass13it211.service;


import re.ktrass13it211.entity.Book;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.ktrass13it211.exception.BookNotFoundException;
import re.ktrass13it211.repository.BookRepository;

import java.util.List;

@Slf4j
@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository repository;

    public BookServiceImpl(BookRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Book> getAllBooks() {
        log.debug("getAllBooks called");
        List<Book> list = repository.findAll();
        log.info("getAllBooks returned {} books", list.size());
        return list;
    }

    @Override
    public Book getBookById(Long id) {
        log.debug("getBookById called with id={}", id);
        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
    }

    @Override
    public Book createBook(Book book) {
        log.debug("createBook called with book={}", book);
        Book saved = repository.save(book);
        log.info("createBook saved book id={}", saved.getId());
        return saved;
    }

    @Override
    public Book updateBook(Long id, Book book) {
        log.debug("updateBook called id={} book={}", id, book);
        Book existing = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setCategory(book.getCategory());
        existing.setQuantity(book.getQuantity());
        Book saved = repository.save(existing);
        log.info("updateBook updated id={}", saved.getId());
        return saved;
    }

    @Override
    public Book patchBook(Long id, Book partial) {
        log.debug("patchBook called id={} partial={}", id, partial);
        Book existing = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
        if (partial.getTitle() != null) existing.setTitle(partial.getTitle());
        if (partial.getAuthor() != null) existing.setAuthor(partial.getAuthor());
        if (partial.getCategory() != null) existing.setCategory(partial.getCategory());
        if (partial.getQuantity() != null) existing.setQuantity(partial.getQuantity());
        Book saved = repository.save(existing);
        log.info("patchBook updated id={}", saved.getId());
        return saved;
    }

    @Override
    public void deleteBook(Long id) {
        log.debug("deleteBook called id={}", id);
        Book existing = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
        repository.delete(existing);
        log.info("deleteBook deleted id={}", id);
    }
}