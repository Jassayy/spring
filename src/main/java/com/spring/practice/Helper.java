package com.spring.practice;

import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

@Component
//@Aspect  //we will need separate JAR files for this
@EnableAspectJAutoProxy
public class Helper {
	
	//@After and @Before are called as advice
	//these takes arguements known as pointcuts
	//we can write execution(public void drive()) as argument
	
//	@Before  //this method will be called before , we also have @After
	public void log() {
		//logs
		System.out.println("Logs from helper");
	}
}
