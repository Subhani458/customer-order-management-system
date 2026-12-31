package com.subbuinfotech.customer_order.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.subbuinfotech.customer_order.dao.OrdersDao;
import com.subbuinfotech.customer_order.dto.Customer;
import com.subbuinfotech.customer_order.dto.Orders;

@Service
public class OrdersService {
	@Autowired
	private OrdersDao dao;
	
	public void saveOrder(Orders orders) {
		dao.saveOrder(orders);
	}
	public void updateOrder(Orders orders) {
		dao.updateOrder(orders);
	}
	
	public Orders FindOrdersById(int id) {
		return dao.FindOrdersById(id);
		
	}
	
	public List<Orders> FindAllOrders() {
		return dao.FindAllByOrders();
		
	}

	
//	public void deleteOrdresById(int id) {
//		dao.deleteOrdersById(id);
//	}
	
	public void deleteOrderById(int id) {
	    dao.deleteOrderById(id);
	}
	
	
	

}
