package com.jeumots.spring_framework_xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
  public static void main(String[] args) {
    

	  ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
	  Student s1=context.getBean("student1",Student.class);
	  System.out.println(s1);
	  s1.getComp().run();
	  
	  Student sTest=context.getBean("student1",Student.class);
	  System.out.println(sTest);
	  sTest.getComp().run();
	  
	  Student s2=(Student) context.getBean("student2");
	  System.out.println(s2);
	  s2.getComp().run();
	  
  }
}
