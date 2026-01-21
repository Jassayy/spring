package com.spring.practice;

import org.springframework.stereotype.Component;

@Component
public class Bike implements Vehicle{
	
	public void drive() {
		System.out.println("Bike is running");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
