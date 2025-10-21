/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.resource;

import com.store.entities.Product;
import com.store.repository.ProductRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT; 
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

/**
 *
 * @author ytchao
 */

@Stateless
@Path("products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {
   @Inject
   private ProductRepository productRepository;
   
    @GET
    public List<Product> listAllProducts() {
        return productRepository.findAll();
    }

    @POST
    public Product createProduct(Product product) {
        return productRepository.create(product);
    }
    
    
    @GET
    @Path("{id}")
    public Product getProductById(@PathParam("id") int id) {
        return productRepository.findById(id).orElse(null);
    }
    

    @PUT
    @Path("{id}")
    public Product updateProduct(@PathParam("id") int id, Product productToUpdate) {
        productToUpdate.setId(id);
        
        return productRepository.update(productToUpdate);
    }
}