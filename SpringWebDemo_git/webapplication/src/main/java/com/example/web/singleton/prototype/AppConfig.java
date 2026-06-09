package com.example.web.singleton.prototype;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.web.singleton.prototype")
public class AppConfig {

	/*@Bean
	public SingletonClass singletonClass() {
		return new SingletonClass();
	}
	
	
	@Bean
	@Scope("prototype")
	public PrototypeClass prototype() {
		return new PrototypeClass();
	}*/
}
