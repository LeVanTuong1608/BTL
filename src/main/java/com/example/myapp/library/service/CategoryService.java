package com.example.myapp.library.service;

import com.example.myapp.library.model.Category;
import com.example.myapp.library.repository.CategoryRepository;
import com.example.myapp.library.validator.ValidationUtil;

import java.util.List;

public class CategoryService {
    private final CategoryRepository categoryRepository = new CategoryRepository();

    public Category addCategory(Category category) {
        ValidationUtil.requireNotBlank(category.getName(), "Tên thể loại");
        return categoryRepository.save(category);
    }

    public boolean updateCategory(Category category) {
        return categoryRepository.update(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public boolean deleteCategory(int id) {
        return categoryRepository.deleteById(id);
    }
}
