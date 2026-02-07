package com.example.demo3456.service;

import com.example.demo3456.model.Category;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {
    private List<Category> listCategory = new ArrayList<>();
    
    public CategoryService() {
        listCategory.add(new Category(1, "Laptop"));
        listCategory.add(new Category(2, "Điện thoại"));
    }
    
    public List<Category> getAll() {
        return listCategory;
    }
    
    public Category get(int id) {
        return listCategory.stream().filter(c -> c.getId() != null && c.getId() == id).findFirst().orElse(null);
    }
    
    public void add(Category newCategory) {
        int maxId = listCategory.stream().map(Category::getId).filter(java.util.Objects::nonNull).mapToInt(Integer::intValue).max().orElse(0);
        newCategory.setId(maxId + 1);
        listCategory.add(newCategory);
    }
}
