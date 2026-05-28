package re.ktrass13it211.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import re.ktrass13it211.entity.Book;
import re.ktrass13it211.exception.BookNotFoundException;
import re.ktrass13it211.repository.BookRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    private BookRepository repo;
    private BookServiceImpl svc;

    @BeforeEach
    void setUp() {
        repo = Mockito.mock(BookRepository.class);
        svc = new BookServiceImpl(repo);
    }

    @Test
    void getAllBooks_returnList() {
        when(repo.findAll()).thenReturn(List.of(
                new Book(1L, "A", "Auth", "Cat", 1),
                new Book(2L, "B", "Auth2", "Cat2", 2)
        ));

        var result = svc.getAllBooks();
        assertEquals(2, result.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    void getBookById_found() {
        var book = new Book(1L, "A", "Auth", "Cat", 1);
        when(repo.findById(1L)).thenReturn(Optional.of(book));

        var result = svc.getBookById(1L);
        assertEquals(book, result);
    }

    @Test
    void getBookById_notFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());
        assertThrows(BookNotFoundException.class, () -> svc.getBookById(1L));
    }

    @Test
    void createBook_success() {
        var book = new Book(null, "New", "Auth", "Cat", 5);
        var saved = new Book(1L, "New", "Auth", "Cat", 5);
        when(repo.save(book)).thenReturn(saved);

        var result = svc.createBook(book);
        assertEquals(saved, result);
        verify(repo, times(1)).save(book);
    }

    @Test
    void deleteBook_notFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());
        assertThrows(BookNotFoundException.class, () -> svc.deleteBook(1L));
        verify(repo, never()).delete(any());
    }
}