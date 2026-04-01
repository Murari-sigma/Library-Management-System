package com.example.ProjectLibManagement.Repository;

import com.example.ProjectLibManagement.Entity.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface BooksRepo extends JpaRepository<Books, Integer> {

}
