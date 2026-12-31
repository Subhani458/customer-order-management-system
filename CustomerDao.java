package com.subbuinfotech.customer_order.dao;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.subbuinfotech.customer_order.Repository.CustomerRepository;
import com.subbuinfotech.customer_order.dto.Customer;
import com.subbuinfotech.customer_order.dto.OrderStatus;
import com.subbuinfotech.customer_order.dto.Orders;
@Repository
public class CustomerDao {
	@Autowired
	private CustomerRepository repo;
	
	public void saveCustomer(Customer customer) {
		  for (Orders order : customer.getOrders()) {
		        order.setOrdertime(LocalDateTime.now());
		        order.setStatus(OrderStatus.PENDING);
		    }
		repo.save(customer);
	}
	
	public void updateCustomer(Customer customer) {
		repo.save(customer);
	}
	
	public Customer FindCustomemrById(int id) {
		Optional<Customer> op=repo.findById(id);
		if(op.isPresent()) {
			return op.get();
		}else
			return null;
	}
	
	public List <Customer> FindAllByCustomer() {
		return repo.findAll();
	}

	
	public void deleteCustomerById(int id) {
		repo.deleteById(id);
	}
	
	//find by email
	public Customer findByEmail(String email) {
	    System.out.println("Email = " + email);
	    Customer customer = repo.findByEmail(email);
	    System.out.println(customer);
	    return customer;
	}	
	

}
