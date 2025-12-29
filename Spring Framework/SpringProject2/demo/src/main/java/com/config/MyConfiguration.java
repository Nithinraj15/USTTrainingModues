package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import com.ust.demo.Bike;
import com.ust.demo.Car;
import com.ust.demo.Student;
import com.ust.demo.Vehicle;

@Configuration
@ComponentScan(basePackages = "com.ust.demo")
public class MyConfiguration {
@Bean
	public Vehicle car() {
		return new Car();
	}
@Bean
	public Vehicle bike() {
		return new Bike();
}

}
