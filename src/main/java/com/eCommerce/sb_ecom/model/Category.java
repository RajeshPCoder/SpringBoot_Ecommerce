package com.eCommerce.sb_ecom.model;

public class Category {
    private Long categoryId;
    private String categoryName;

    public Category() {
    }

    public Category(Long categoryId, String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
//Spring/Jackson does not directly call your parameterized constructor by default.
//
//When Spring sees:
//
//@RequestBody Category category
//
//this happens internally:
//
//Jackson receives the JSON
//{
//  "categoryId": 1,
//  "categoryName": "Travel"
//}
//It tries to create a Category object
//By default, Jackson does this in 2 steps:
//Step 1 → create an empty object using:
//new Category()
//Step 2 → fill values using setters:
//setCategoryId(1)
//setCategoryName("Travel")
//
//So internally it behaves like:
//
//Category c = new Category();
//
//c.setCategoryId(1);
//c.setCategoryName("Travel");
//
//That is why the empty constructor is needed.