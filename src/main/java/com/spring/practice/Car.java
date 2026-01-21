package com.spring.practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle{
	
	@Autowired //works when we are having annotation based context
	private Tyre tyre;
	
	
	
	public Tyre getTyre() {
		return tyre;
	}



	public void setTyre(Tyre tyre) {
		this.tyre = tyre;
	}



	public void drive() {
		System.out.println("Car is running " + tyre);
	}
	
	
}
