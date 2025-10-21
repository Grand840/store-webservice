/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.repository;


import com.store.entities.Customer;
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
public class CustomerRepository {

    @PersistenceContext(unitName = "storePU")
    private EntityManager em;

    public List<Customer> findAll() {
        return em.createQuery("SELECT c FROM Customer c", Customer.class)
                 .getResultList();
    }


    public Optional<Customer> findById(int id) {
        Customer customer = em.find(Customer.class, id);
        return Optional.ofNullable(customer);
    }


    public Customer create(Customer customer) {
        em.persist(customer);
        return customer;
    }
}
