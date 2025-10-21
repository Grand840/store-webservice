/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.repository;

import com.store.entities.Product;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author ytchao
 */


@Stateless
public class ProductRepository {

    @PersistenceContext(unitName = "storePU")
    private EntityManager em;

    public List<Product> findAll() {
        return em.createQuery("SELECT p FROM Product p", Product.class)
                 .getResultList();
    }

    public Optional<Product> findById(int id) { 
        Product product = em.find(Product.class, id);
        return Optional.ofNullable(product);
    }

    public Product create(Product product) {
        em.persist(product);
        return product;
    }
    
    public Product update(Product product) {
        return em.merge(product);
    }
}
