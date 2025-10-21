/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.store.repository;

import com.store.entities.Category;
import jakarta.persistence.EntityManager; 
import jakarta.persistence.TypedQuery;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

// Imports JUnit et Mockito
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith; 
import org.mockito.InjectMocks;
import org.mockito.Mock;  
import org.mockito.junit.jupiter.MockitoExtension; 

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*; 


/**
 *
 * @author ytchao
 */


@ExtendWith(MockitoExtension.class) 
public class CategoryRepositoryTest {

    @Mock
    private EntityManager em;

    @Mock
    private TypedQuery<Category> query;

    @InjectMocks
    private CategoryRepository categoryRepository;


    @Test
    void testFindAll() {
       
        Category cat1 = new Category(); cat1.setId(1); cat1.setName("Cat 1");
        Category cat2 = new Category(); cat2.setId(2); cat2.setName("Cat 2");
        List<Category> expectedCategories = Arrays.asList(cat1, cat2);

        when(em.createQuery("SELECT c FROM Category c", Category.class)).thenReturn(query);
        
        when(query.getResultList()).thenReturn(expectedCategories);

        List<Category> actualCategories = categoryRepository.findAll();

        assertNotNull(actualCategories);
        assertEquals(2, actualCategories.size());
        assertEquals("Cat 1", actualCategories.get(0).getName());

        verify(em).createQuery("SELECT c FROM Category c", Category.class);
        verify(query).getResultList();
    }

    @Test
    void testFindById_Found() {

        Category expectedCategory = new Category();
        expectedCategory.setId((int) 1L);
        expectedCategory.setName("Found Cat");

        when(em.find(Category.class, 1L)).thenReturn(expectedCategory);

        Optional<Category> actualOptional = categoryRepository.findById(1L);

        assertTrue(actualOptional.isPresent());
        assertEquals("Found Cat", actualOptional.get().getName());

        verify(em).find(Category.class, 1L);
    }

    @Test
    void testFindById_NotFound() {
        
        when(em.find(Category.class, 99L)).thenReturn(null);

        Optional<Category> actualOptional = categoryRepository.findById(99L);

        assertFalse(actualOptional.isPresent());

        verify(em).find(Category.class, 99L);
    }

    @Test
    void testCreate() {
        Category categoryToCreate = new Category();
        categoryToCreate.setName("New Cat");

        Category createdCategory = categoryRepository.createCategory(categoryToCreate);

        assertNotNull(createdCategory);
        assertEquals("New Cat", createdCategory.getName());
       
        verify(em, times(1)).persist(categoryToCreate);

    }
}