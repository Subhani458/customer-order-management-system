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
import com.subbuinfotech.customer_order.dto.Orders;

import com.subbuinfotech.customer_order.service.OrdersService;

@RestController
public class OrdersController {
	@Autowired
	private OrdersService service;
	@PostMapping("/order/save")
	public void saveOrder(@RequestBody Orders order) {
		service.saveOrder(order);
	}
	@PostMapping("/order/update")
	public void updateOrder(@RequestBody Orders order) {
		service.updateOrder(order);
	}
	
	@GetMapping("/Orders/find")
	public Orders FindOrdersById(@RequestParam int id) {
		return service.FindOrdersById(id);
		
		
	}
	
	@GetMapping("/Orders/findAll")
	public List<Orders> FindAllOrders(){
		return service.FindAllOrders();
	}
	
//	@DeleteMapping("/Orders/deletee")
//	public void deleteCustomerById(@RequestParam int id) {
//		service.deleteOrdresById(id);
//	}
//	
	
	@DeleteMapping("/order/delete")
	public void deleteOrderById(@RequestParam int id) {
	    service.deleteOrderById(id);
	}

}
