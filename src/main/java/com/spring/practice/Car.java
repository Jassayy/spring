package com.spring.practice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//aspect oriented programming
 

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
		
		// log --> 2 lines
		//we also write a security code --> 1-2 lines
		//more code and more code
		//instead of writing all this here
		//create a helper file
		//and call methods -> for ref see Helper.java
//		log(); 
		//but we dont need to even call these methods
		//just write business logic in the method
		//the Helper class will be called as aspect with aspet annotation
		
		
		//business logic suppose
		System.out.println("Car is running " + tyre);
		
		//log --> 2 lines here as well
	}
	
	
}
