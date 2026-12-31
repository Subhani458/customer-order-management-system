package com.subbuinfotech.customer_order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.subbuinfotech.customer_order.dto.Customer;
import com.subbuinfotech.customer_order.service.CustomerService;
@RestController
public class CustomerController {
	@Autowired
	private CustomerService service;
	
	@PostMapping("/customer/save")
	public void saveCustomer(@RequestBody Customer customer) {
		service.saveCustomer(customer);
		
	}
	@PostMapping("/customer/update")
	public void saveUpdate(@RequestBody Customer customer) {
		service.updateCustomer(customer);
	}
	
	@GetMapping("/customer/find")
	public Customer FindCustomerById(@RequestParam int id) {
		return service.FindCustomerById(id);
		
		//http://localhost:8080/customer/find?id=52
	}
	
	@GetMapping("/customer/findAll")
	public List<Customer> FindAllCustomer(){
		return service.FindAllCustomer();
	}
	
	@DeleteMapping("/customer/delete")
	public void deleteCustomerById(@RequestParam int id) {
		service.deleteCustomerById(id);
		
		//http://localhost:8080/customer/delete?id=4
	}
	
	//email
	@GetMapping("/customer/find/email")
	public void FindByEmail(@RequestParam String email) {
		service.FindByEmail(email);
	}

}
