package com.java.basics;

import java.util.function.Function;
import java.util.function.Supplier;

class Customer{
	public Customer() {
		System.out.println("i am regular here....");
	}
	String name;
	public Customer(String name) {
		this.name = name;
	}
}
public class CustomerDemo {
	public static void main(String[] args) {
		Supplier<Customer> sup = Customer::new;
		Customer c = sup.get();
		System.out.println(c);
		
		Function<String,Customer> fun = Customer::new;
		Customer ct  = fun.apply("Keerthi");
		System.out.println(ct.name);
	}
}
