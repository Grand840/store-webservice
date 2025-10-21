/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.mapper;

import com.store.dto.CategoryDTO;
import com.store.entities.Category;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;  
import static org.junit.jupiter.api.Assertions.*; 


/**
 *
 * @author ytchao
 */


public class CategoryMapperTest {

    private CategoryMapper categoryMapper;

    @BeforeEach
    void setUp() {
        categoryMapper = new CategoryMapper();
    }

    @Test
    void testToDTO() {
        
        Category entity = new Category();
        entity.setId(1);
        entity.setName("Test Category");

        CategoryDTO dto = categoryMapper.toDTO(entity);

        assertNotNull(dto);
        assertEquals(1, dto.getId());
        assertEquals("Test Category", dto.getName());
    }

    @Test
    void testToEntity() {
        
        CategoryDTO dto = new CategoryDTO();
        dto.setId(5); 
        dto.setName("DTO Name");

        
        Category entity = categoryMapper.toEntity(dto);

       
        assertNotNull(entity);
        assertEquals("DTO Name", entity.getName());
        assertEquals(0, entity.getId()); 
    }

    @Test
    void testToDTO_withNullInput() {
       
        CategoryDTO dto = categoryMapper.toDTO(null);
        assertNull(dto); 
    }

    @Test
    void testToEntity_withNullInput() {
        
        Category entity = categoryMapper.toEntity(null);
        assertNull(entity); 
    }
}