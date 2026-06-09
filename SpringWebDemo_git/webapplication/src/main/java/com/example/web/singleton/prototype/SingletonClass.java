package com.example.web.singleton.prototype;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;


@Component
public class SingletonClass {
	
	/*
	 * @Autowired private PrototypeClass prototypeClass;
	 */
	
	// First way for prototype class injection
	
	/*@Autowired
	private ObjectFactory<PrototypeClass> prototypeClassFactory;
	
	public void print() {
		System.out.println("SingletonClass: " + this);
		System.out.println("PrototypeClass: " + prototypeClassFactory.getObject());
	}
	*/
	//2nd way for prototype class injection
	/*@Autowired
	private ObjectProvider<PrototypeClass> prototypeClassProvider;
	
	public void print() {
		System.out.println("SingletonClass: " + this);
		System.out.println("PrototypeClass: " + prototypeClassProvider.getObject());
	}
	*/
	
	//3rd way for prototype class injection

	/*@Lookup
	public PrototypeClass getPrototypeClass() {
		return null; // Spring will override this method to return a new instance of PrototypeClass
	}*/
	
	
	/*public void print() {
		System.out.println("SingletonClass: " + this);
		System.out.println("PrototypeClass: " + getPrototypeClass());
	}*/
	
	//private Provider<PrototypeClass> prototypeClassProvider;
	
	/*@Autowired
	private javax.inject.Provider<PrototypeClass> prototypeClassProvider;
	public void print() {
		System.out.println("SingletonClass: " + this);
		System.out.println("PrototypeClass: " + prototypeClassProvider.get());
	}*/
	
	//4th way for prototype class injection
	@Autowired
	ApplicationContext annotationContext;
	
	public void print() {
		System.out.println("SingletonClass: " + this);
		System.out.println("PrototypeClass: " + annotationContext.getBean(PrototypeClass.class));
	}
	

}
