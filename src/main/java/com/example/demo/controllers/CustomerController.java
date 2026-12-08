package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entities.Customer;
import com.example.demo.services.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
   
	@Autowired
	private  CustomerService customerService;

    @GetMapping()
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    	/*Customer c1 = new Customer (1, "lola bee");
    	Customer c2 = new Customer (2, "abc hash");
    	Customer c3 = new Customer (3, "xyz");
    	
    	List<Customer> customers = List.of(c1, c2, c3);
    	return customers;*/

    }
    
    


    
}