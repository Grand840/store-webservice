/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.resource;

import com.store.entities.PurchaseOrder;
import com.store.repository.PurchaseOrderRepository;
import com.store.service.PurchaseOrderService;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import java.util.List;

/**
 *
 * @author ytchao
 */


@Stateless
@Path("purchaseorders")
// ...
public class PurchaseOrderResource {
    
    @Inject
    private PurchaseOrderRepository orderRepository;
    
    @Inject
    private PurchaseOrderService orderService;
    
    @GET
    public List<PurchaseOrder> listAllOrders(){
        return orderRepository.findAll();
    }
    
    
    @POST
    public PurchaseOrder createOrder(PurchaseOrder order) {
        return orderService.createOrder(order);
    }
}