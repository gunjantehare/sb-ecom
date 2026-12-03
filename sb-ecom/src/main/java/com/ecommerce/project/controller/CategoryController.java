package com.ecommerce.project.controller;

import com.ecommerce.project.config.AppConstants;
import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;
import com.ecommerce.project.service.categoryservice;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CategoryController {
    @Autowired
    private categoryservice CategoryService;


    @GetMapping("/api/public/categories")
    public ResponseEntity<CategoryResponse> getAllcategories(
            @RequestParam( name = "pageNumber", defaultValue = AppConstants.Page_number,required = false) Integer pageNumber,
            @RequestParam (name = "pageSize",defaultValue = AppConstants.Page_Size,required = false) Integer pageSize ,
            @RequestParam(name = "sortBy",defaultValue = AppConstants.Sort_Categories_By,required = false) String sortBy,
            @RequestParam(name = "sortOrder",defaultValue = AppConstants.Sort_DIR,required = false)String sortOrder ){
        CategoryResponse categoryResponse = CategoryService.getAllcategories(pageNumber,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(categoryResponse,HttpStatus.OK);
    }

    @PostMapping("/api/public/categories")
    public ResponseEntity<CategoryDTO> createcategory(@Valid @RequestBody CategoryDTO categoryDTO){
        CategoryDTO savedcategoryDTO = CategoryService.createcategory(categoryDTO);
        return new ResponseEntity<>(
                savedcategoryDTO,
                HttpStatus.CREATED) ;
    }

    @DeleteMapping("/api/public/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable long categoryId){
            CategoryDTO status = CategoryService.deleteCategory(categoryId);
            return new ResponseEntity<>(status, HttpStatus.OK);
    }

     @PutMapping ("/api/public/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> updateCategory(@RequestBody CategoryDTO categoryDTO, @PathVariable long categoryId){
            CategoryDTO savedCategoryDTO = CategoryService.updateCategory(categoryDTO,categoryId);
            return new ResponseEntity<>(savedCategoryDTO, HttpStatus.OK);

    }

}