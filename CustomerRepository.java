package com.subbuinfotech.customer_order.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.subbuinfotech.customer_order.dto.Customer;
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
	 Customer findByEmail(String email);

}
