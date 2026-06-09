package com.example.web.jpa.webapplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
class A {
	@Autowired
	@Lazy
	 private B b;
		/*
		 * @Autowired public A(B b) { this.b = b; }
		 */
}