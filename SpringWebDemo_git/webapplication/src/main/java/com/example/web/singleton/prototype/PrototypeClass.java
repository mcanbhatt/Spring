package com.example.web.singleton.prototype;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeClass {
	
	public PrototypeClass() {
		System.out.println("PrototypeClass instance created: " + this);
	}

}
