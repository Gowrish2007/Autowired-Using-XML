package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutoWiredXmlDemo {
@SuppressWarnings("resource")
public static void main(String[] args) {
	ApplicationContext context=new ClassPathXmlApplicationContext("beanconfig.xml");
	Student s1=context.getBean(Student.class);
	s1.display();
}
}
