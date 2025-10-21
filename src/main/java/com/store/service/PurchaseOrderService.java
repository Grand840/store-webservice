/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.service;

import com.store.entities.Customer;
import com.store.entities.OrderItem;
import com.store.entities.Product;
import com.store.entities.PurchaseOrder;
import com.store.repository.CustomerRepository; // <-- On a besoin des autres repos
import com.store.repository.ProductRepository;
import com.store.repository.PurchaseOrderRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

/**
 *
 * @author ytchao
 */

@Stateless
public class PurchaseOrderService {

    @Inject
    private PurchaseOrderRepository orderRepository;

    @Inject
    private CustomerRepository customerRepository;

    @Inject
    private ProductRepository productRepository;

    
    public PurchaseOrder createOrder(PurchaseOrder order) {
        

        if (order.getCustomer() != null && order.getCustomer().getId() != 0) {
            Customer managedCustomer = customerRepository.findById(order.getCustomer().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Client inconnu"));
            order.setCustomer(managedCustomer);
        }


        if (order.getOrderItems() != null) {
            for (OrderItem item : order.getOrderItems()) {
                
                item.setPurchaseOrder(order); 
                
                if (item.getProduct() != null && item.getProduct().getId() != 0) {
                    Product managedProduct = productRepository.findById(item.getProduct().getId())
                            .orElseThrow(() -> new IllegalArgumentException("Produit inconnu"));
                    item.setProduct(managedProduct);
                }
            }
        }
        
        return orderRepository.create(order);
    }
}