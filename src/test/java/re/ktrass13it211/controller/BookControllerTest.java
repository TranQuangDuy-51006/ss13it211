
package re.ktrass13it211.controller;


import org.springframework.test.context.bean.override.mockito.MockitoBean;
import re.ktrass13it211.entity.Book;
import re.ktrass13it211.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;

    @MockitoBean
    BookService svc;

    @Test
    void getAll_returns200AndList() throws Exception {
        var books = List.of(new Book(1L,"A","Auth","Cat",1));
        Mockito.when(svc.getAllBooks()).thenReturn(books);

        mvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void getById_found_returns200() throws Exception {
        var book = new Book(1L,"A","Auth","Cat",1);
        Mockito.when(svc.getBookById(1L)).thenReturn(book);

        mvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getById_notFound_returns404() throws Exception {
        Mockito.when(svc.getBookById(1L)).thenThrow(new re.ktrass13it211.exception.BookNotFoundException("Not found"));

        mvc.perform(get("/api/books/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void post_create_returns201() throws Exception {
        var req = new Book(null,"New","Auth","Cat",3);
        var saved = new Book(1L,"New","Auth","Cat",3);
        Mockito.when(svc.createBook(any(Book.class))).thenReturn(saved);

        mvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }
}