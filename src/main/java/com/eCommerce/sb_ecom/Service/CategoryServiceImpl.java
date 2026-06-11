package com.eCommerce.sb_ecom.Service;

import com.eCommerce.sb_ecom.model.Category;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
                .findFirst().orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"resource not found"));
        if(category == null) return "category not found";

        categories.remove(category);
        return "category with categroyid: "+categoryId+" deleted successfully!!";
    }

    @Override
    public Category updateCategory(Category category, Long categoryId) {
        Optional<Category> optionalCategory= categories.stream()
                .filter(c-> c.getCategoryId().equals(category.getCategoryId())).findFirst();

        if(optionalCategory.isPresent()){
            Category existingCategory= optionalCategory.get();
            existingCategory.setCategoryName(category.getCategoryName());
            return existingCategory;
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"category not found");
        }

    }
}
