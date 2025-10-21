/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.mapper;

import com.store.dto.OrderDTO;
import com.store.dto.OrderItemDTO;
import com.store.entities.Customer;
import com.store.entities.OrderItem;
import com.store.entities.PurchaseOrder;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.stream.Collectors; 

/**
 *
 * @author ytchao
 */

@Stateless
public class OrderMapper {

    @Inject
    private OrderItemMapper orderItemMapper;

    public OrderDTO toDTO(PurchaseOrder order) {
        if (order == null) {
            return null;
        }
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setDate(order.getDate());
        dto.setStatus(order.getStatus());
        if (order.getCustomer() != null) {
            dto.setCustomerId(order.getCustomer().getId());
        }

        if (order.getOrderItems() != null) {
            dto.setOrderItems(
                order.getOrderItems().stream()
                     .map(orderItemMapper::toDTO)
                     .collect(Collectors.toList())
            );
        }
        return dto;
    }

    public PurchaseOrder toEntity(OrderDTO dto) {
        if (dto == null) {
            return null;
        }
        PurchaseOrder order = new PurchaseOrder();
        order.setDate(dto.getDate());
        order.setStatus(dto.getStatus());

        if (dto.getCustomerId() != 0) {
            Customer customer = new Customer();
            customer.setId(dto.getCustomerId());
            order.setCustomer(customer);
        }

        if (dto.getOrderItems() != null) {
            order.setOrderItems(
                dto.getOrderItems().stream()
                   .map(itemDTO -> {
                       OrderItem item = orderItemMapper.toEntity(itemDTO);
                       item.setPurchaseOrder(order);
                       return item;
                   })
                   .collect(Collectors.toList())
            );
        }
        return order;
    }
}