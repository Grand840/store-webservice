/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.mapper;


import com.store.dto.OrderItemDTO;
import com.store.entities.OrderItem;
import com.store.entities.Product;
import jakarta.ejb.Stateless;

/**
 *
 * @author ytchao
 */

@Stateless
public class OrderItemMapper {

    public OrderItemDTO toDTO(OrderItem item) {
        if (item == null) {
            return null;
        }
        OrderItemDTO dto = new OrderItemDTO();
        dto.setId(item.getId());
        dto.setQuantity(item.getQuantity());
        if (item.getProduct() != null) {
            dto.setProductId(item.getProduct().getId());
        }
        return dto;
    }

    public OrderItem toEntity(OrderItemDTO dto) {
        if (dto == null) {
            return null;
        }
        OrderItem item = new OrderItem();
        
        item.setQuantity(dto.getQuantity());

        if (dto.getProductId() != 0) {
            Product product = new Product();
            product.setId(dto.getProductId());
            item.setProduct(product);
        }
        return item;
    }
}