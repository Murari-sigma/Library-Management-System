package com.example.ProjectLibManagement.Service;

import com.example.ProjectLibManagement.Entity.Books;
import com.example.ProjectLibManagement.Entity.Category;
import com.example.ProjectLibManagement.Exceptions.ResourceNotFoundException;
import com.example.ProjectLibManagement.Repository.BooksRepo;
import com.example.ProjectLibManagement.Repository.CategoryRepo;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class BooksServiceImpl implements BooksService {
    private final BooksRepo booksRepo;
    private final CategoryRepo categoryRepo;

    public BooksServiceImpl(BooksRepo booksRepo, CategoryRepo categoryRepo) {
        this.booksRepo = booksRepo;
        this.categoryRepo = categoryRepo;
    }

    @Override
    public Books saveBooks(Books books) {
        if (books.getCategory() == null || books.getCategory().getCategoryid() == null) {
            throw new ResourceNotFoundException("Category id missing in Books object");
        }

        Integer categoryid = books.getCategory().getCategoryid();
        Category category = categoryRepo.findById(categoryid)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + categoryid));

        books.setCategory(category);
        return booksRepo.save(books);
    }

    @Override
    public List<Books> getAllBooks() {
        return booksRepo.findAll();
    }

    @Override
    public Books getBooksById(Integer id) {
        return booksRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Books not found with id" + id));

    }

    @Override
    public Books updateBooks(Integer booksid, Books books) {

        Books existingBooks = booksRepo.findById(booksid)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + booksid));

        existingBooks.setBookName(books.getBookName());
        existingBooks.setAuthor(books.getAuthor());
        existingBooks.setPrice(books.getPrice());
        existingBooks.setQuantity(books.getQuantity());

        if (books.getCategory() != null && books.getCategory().getCategoryid() != null) {

            Integer categoryid = books.getCategory().getCategoryid();

            Category category = categoryRepo.findById(categoryid)
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + categoryid));

            existingBooks.setCategory(category);
        }

        return booksRepo.save(existingBooks);
    }
        @Override
        public void deleteBooks(Integer booksid) {

            Books existingBook = booksRepo.findById(booksid)
                    .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + booksid));

            booksRepo.delete(existingBook);
        }
    }

