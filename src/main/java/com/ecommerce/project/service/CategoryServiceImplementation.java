package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import com.ecommerce.project.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImplementation implements CategoryService {

   // private List<Category> categories = new ArrayList<Category>();
    private Long nextID = 1L;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category) {
        category.setCategoryID(nextID++);
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryID) {
        Category category = categoryRepository.findById(categoryID).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
        List<Category> categories = categoryRepository.findAll();
        categoryRepository.delete(category);
        return "Category with CategoryID : " + categoryID + " deleted successfully !!";
    }

    @Override
    public Category updateCategory(Category category, Long categoryID) {
        Category savedCategory =categoryRepository.findById(categoryID)
.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resourece not found"));

        category.setCategoryID(categoryID);
        savedCategory = categoryRepository.save(category);
        return savedCategory;
    }
}
