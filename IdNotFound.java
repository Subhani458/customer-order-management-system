package com.subbuinfotech.customer_order.execption;

public class IdNotFound extends RuntimeException {
	String msg="IdNotFound";
	private String message() {
		return msg;

	}

}
