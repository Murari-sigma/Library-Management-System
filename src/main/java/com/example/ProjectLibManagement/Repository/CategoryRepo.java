package com.example.ProjectLibManagement.Repository;

import com.example.ProjectLibManagement.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, Integer> {
}
