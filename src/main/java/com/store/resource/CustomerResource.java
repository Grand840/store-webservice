/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.resource;

import com.store.entities.Customer;
import com.store.repository.CustomerRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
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
@Path("customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {

    @Inject
    private CustomerRepository customerRepository;

    @GET
    public List<Customer> listAllCustomers() {
        return customerRepository.findAll();
    }

    @POST
    public Customer createCustomer(Customer customer) {
        return customerRepository.create(customer);
    }

    @GET
    @Path("{id}")
    public Customer getCustomerById(@PathParam("id") int id) {
        return customerRepository.findById(id).orElse(null);
    }
}
