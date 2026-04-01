package com.example.ProjectLibManagement.Service;

import com.example.ProjectLibManagement.Entity.Books;

import java.util.List;

public interface BooksService {
    Books saveBooks(Books books);
    List<Books> getAllBooks();
    Books getBooksById(Integer id);
    Books updateBooks(Integer id, Books books);
    void deleteBooks(Integer id);

}
