package com.subbuinfotech.customer_order.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.subbuinfotech.customer_order.dao.CustomerDao;
import com.subbuinfotech.customer_order.dto.Customer;
@Service
public class CustomerService {
	@Autowired
	private CustomerDao dao;
	
	public void saveCustomer(Customer customer) {
		dao.saveCustomer(customer);
	}
	public void updateCustomer(Customer customer) {
		dao.updateCustomer(customer);
	}
	
	public Customer FindCustomerById(int id) {
		return dao.FindCustomemrById(id);
		
	}
	
	public List<Customer> FindAllCustomer() {
		return dao.FindAllByCustomer();
		
	}

	
	public void deleteCustomerById(int id) {
		dao.deleteCustomerById(id);
	}
	
	//email
	public void FindByEmail(String email){
		dao.findByEmail(email);
	}
	

}
