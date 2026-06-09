package com.example.web.jpa.webapplication;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
class B {
	@Autowired
    private  A a;
	
	/*
	 * @Autowired public B(A a) { this.a = a; }
	 */
}