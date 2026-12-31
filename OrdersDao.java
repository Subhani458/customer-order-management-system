package com.subbuinfotech.customer_order.dao;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import com.subbuinfotech.customer_order.Repository.OrdersRepository;
import com.subbuinfotech.customer_order.dto.Customer;
import com.subbuinfotech.customer_order.dto.OrderStatus;
import com.subbuinfotech.customer_order.dto.Orders;
import com.subbuinfotech.customer_order.execption.IdNotFound;

@Repository
public class OrdersDao {
	
	@Autowired
	private OrdersRepository repo;
	
	
	public void saveOrder(Orders orders) {
		 orders.setOrdertime(LocalDateTime.now());
	     orders.setStatus(OrderStatus.PENDING);
		repo.save(orders);
		
	}
	
	public void updateOrder(Orders orders) {
		repo.save(orders);
	}
	
	public Orders FindOrdersById(int id) {
		Optional<Orders> op=repo.findById(id);
		if(op.isPresent()) {
			return op.get();
		}else
			return null;
	}
	
	public List <Orders> FindAllByOrders() {
		return repo.findAll();
	}
	
	
//	public void deleteOrdersById(int id) {
//		repo.deleteById(id);
//	}
	
	public void deleteOrderById(int id) {

	    Optional<Orders> op = repo.findById(id);

	    if (op.isPresent()) {
	        repo.deleteById(id);
	    } else {
	        throw new IdNotFound();
	    }
	}
		
	

}
