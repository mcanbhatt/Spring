package com.example.web.singleton.prototype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//import com.epam.dsa.practice.hello.interv.dynamic.prog.AppConfig;

//@SpringBootApplication
public class Main {

	public static void main(String[] args) {
		//ApplicationContext context = SpringApplication.run(Main.class, args);
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		SingletonClass singletonBean1 = context.getBean(SingletonClass.class);
		SingletonClass singletonBean2 = context.getBean(SingletonClass.class);
		System.out.println("Singleton Bean 1: " + singletonBean1);
		System.out.println("Singleton Bean 2: " + singletonBean2);
		System.out.println("Are both singleton beans the same? " + (singletonBean1 == singletonBean2));
		System.out.println("--------------------------------------------------");
		PrototypeClass prototypeBean1 = context.getBean(PrototypeClass.class);
		PrototypeClass prototypeBean2 = context.getBean(PrototypeClass.class);
		System.out.println("Prototype Bean 1: " + prototypeBean1);
		System.out.println("Prototype Bean 2: " + prototypeBean2);
		
		System.out.println("Are both prototype beans the same? " + (prototypeBean1 == prototypeBean2));
		
		System.out.println("--------------------------------------------------");
		singletonBean1.print();
		singletonBean2.print();
		
		//System.out.println(singletonBean1.getPrototypeClass());
		//System.out.println(singletonBean2.getPrototypeClass());
	}

}
