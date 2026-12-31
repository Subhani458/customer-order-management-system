package com.subbuinfotech.customer_order.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.subbuinfotech.customer_order.dto.Orders;



public interface OrdersRepository extends JpaRepository<Orders, Integer> {

}
