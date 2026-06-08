package com.eCommerce.sb_ecom.Service;

import com.eCommerce.sb_ecom.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

// @Service tells Spring:
//“This class contains business logic and should be managed by Spring as a bean.”

    public List<Category> categories= new ArrayList<>();
    Long categoryId=1L;

    @Override
    public List<Category> getAllCategories() {
        return categories;
    }

    @Override
    public void createCategory(Category category) {
        category.setCategoryId(categoryId++);
        categories.add(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Category category= categories.stream().filter(c -> c.getCategoryId().equals(categoryId))
                .findFirst().orElse(null);
        if(category == null) return "category not found";

        categories.remove(category);
        return "category with categroyid: "+categoryId+" deleted successfully!!";
    }
}
