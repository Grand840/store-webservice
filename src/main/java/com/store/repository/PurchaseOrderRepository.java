/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.repository;

import com.store.entities.PurchaseOrder;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author ytchao
 */

@Stateless
public class PurchaseOrderRepository {

    @PersistenceContext(unitName = "storePU")
    private EntityManager em;

    public List<PurchaseOrder> findAll() {
        return em.createQuery("SELECT po FROM PurchaseOrder po", PurchaseOrder.class)
                 .getResultList();
    }

    public PurchaseOrder create(PurchaseOrder order) {
        em.persist(order);
        return order;
    }
}