package com.ecommerce.project.service;

import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;


public interface categoryservice {
    CategoryDTO deleteCategory(long categoryId);

    CategoryResponse getAllcategories(Integer pageNumber, Integer pageSize,String sortBy, String sortOrder);

    CategoryDTO createcategory(CategoryDTO categoryDTO);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, long categoryId);

}
