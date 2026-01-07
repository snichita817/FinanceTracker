package com.unibuc.management.service;

import com.unibuc.management.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {

    Category createCategory(Long userId, Category category);

    Optional<Category> getCategoryById(Long id);

    List<Category> getAllCategories();

    List<Category> getCategoriesByUserId(Long userId);

    Category updateCategory(Long id, Category category);

    void deleteCategory(Long id);
}

