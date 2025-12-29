package com.ust.demo;
@Component("car")
public class Car implements Vehicle{
	public void service() {
		System.out.println("Car in Service");
	}
}