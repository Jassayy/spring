package com.spring.practice;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Car car = new Car();
//		car.drive();

		// now if we want bike
		// we have to do
//		Bike obj = new Bike();
//		obj.drive();

		// but we dont want to update the class everytime we want something else
		// we want this class to be indepndent irrespective of the obj type getting
		// instantiated
		// this is where dependency injection comes into play
		// create an interface

		// so now instead of car or bike we can make an object of type vehicle
//		Vehicle veh = new Car(); // or we can do new Bike()
//		veh.drive();

		// but why to even change the right hand side class
		// this is where spring framework comes into play

//		Vehicle object = getBean("vehicle");

		// getBean belongs to 2 interfaces we can use either of them
		// BeanFactory or ApplicationContext

		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//		ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

		Vehicle vehicle = context.getBean("car", Vehicle.class); // we are passing vehicle.class as getbean will
																		// give object of other type we need to type
																		// cast it into vehicle
		vehicle.drive();

		Tyre tyre = context.getBean("tyre", Tyre.class); // -> GOES THROUGH CONSTRUCTOR INJECTION IN XML FILE OR SETTERS INJECTION

		System.out.println(tyre);

	}

}
