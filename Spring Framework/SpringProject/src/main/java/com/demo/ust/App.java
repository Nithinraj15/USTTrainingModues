package com.demo.ust;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	ApplicationContext context = new ClassPathXmlApplicationContext("SpringConfig.xml");
    //    // System.out.println("Hello World!");
    //    Student student = (Student) context.getBean("st1");
    //      student.show();
    }
}
