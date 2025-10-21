/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.resource;

import com.store.dto.CategoryDTO;
import com.store.entities.Category;
import com.store.mapper.CategoryMapper;
import com.store.repository.CategoryRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author ytchao
 */
@Stateless
@Path("categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryResource {
    
    @Inject
    private CategoryRepository categoryRepository;
    
    @Inject
    private CategoryMapper categoryMapper;
    
    @GET
    public List<CategoryDTO> listAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        
        return categories.stream()
                         .map(categoryMapper::toDTO)
                         .collect(Collectors.toList());
    }
    
    @POST
    public CategoryDTO createCategory(CategoryDTO dto) {
        Category newCategory = categoryMapper.toEntity(dto);
        Category savedCategory = categoryRepository.createCategory(newCategory);
        return categoryMapper.toDTO(savedCategory);
    }
    
}
