package com.eCommerce.sb_ecom.Controller;


import com.eCommerce.sb_ecom.Service.CategoryService;
import com.eCommerce.sb_ecom.Service.CategoryServiceImpl;
import com.eCommerce.sb_ecom.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CategoryController {

    @Autowired
    private CategoryService serviceCategory;

//    public CategoryController(CategoryService serviceCategory) {
//        this.serviceCategory = serviceCategory;
//    }

    @GetMapping("/api/public/categories")
    public List<Category> getAllCategories(){
        return serviceCategory.getAllCategories();
    }

    @PostMapping("/api/public/categories")
    public String createCategory(@RequestBody Category category){
        serviceCategory.createCategory(category);
        return "category added successfully!";
    }

    @DeleteMapping("api/admin/categories/{categoryId}")
    public String deleteCategory(@PathVariable("categoryId") Long categoryId){
        String status=serviceCategory.deleteCategory(categoryId);
        return status;
    }




}
