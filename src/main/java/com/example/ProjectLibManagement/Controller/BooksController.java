package com.example.ProjectLibManagement.Controller;

import com.example.ProjectLibManagement.Entity.Books;
import com.example.ProjectLibManagement.Service.BooksService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BooksController {
    private final BooksService booksService;

    public BooksController(BooksService booksService) {
        this.booksService = booksService;
    }

    @PostMapping("/categories")
    public Books saveBooks(@RequestBody Books books){
        return booksService.saveBooks(books);
    }

    @GetMapping
    public List<Books> getAllBooks(){
        return booksService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Books getBooksById(@PathVariable Integer id){
        return booksService.getBooksById(id);
    }

    @PutMapping("/{id}")
    public Books updateBooks(@PathVariable Integer id,@RequestBody Books books){
        return booksService.updateBooks(id, books);
    }

    @DeleteMapping("/{id}")
    public String deleteBooks(@PathVariable Integer id){
        booksService.deleteBooks(id);
        return "Deleted successfully";
    }


}
