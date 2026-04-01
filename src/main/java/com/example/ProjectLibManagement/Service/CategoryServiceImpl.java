package com.example.ProjectLibManagement.Service;

import com.example.ProjectLibManagement.Entity.Books;
import com.example.ProjectLibManagement.Entity.Category;
import com.example.ProjectLibManagement.Exceptions.ResourceNotFoundException;
import com.example.ProjectLibManagement.Repository.CategoryRepo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepo categoryRepo;

    public CategoryServiceImpl(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    @Override
    public Category saveCategory(Category category) {
        return categoryRepo.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public Category getCategoryById(Integer id) {
        return categoryRepo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Category not found with id = "+id));
    }

    @Override
    public Category updateCategory(Integer id, Category category) {
        Category existingCategory = categoryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));

        existingCategory.setCategoryName(category.getCategoryName());
        existingCategory.setDepartment(category.getDepartment());
        existingCategory.setShelfNo(category.getShelfNo());
        existingCategory.setFloor(category.getFloor());

        return categoryRepo.save(existingCategory);
    }

    @Override
    public void deleteCategory(Integer id) {
        Category existingCategory = categoryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));

        categoryRepo.delete(existingCategory);
    }
}
