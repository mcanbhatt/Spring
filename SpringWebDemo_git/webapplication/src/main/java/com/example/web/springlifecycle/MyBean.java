package com.example.web.springlifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.*;

/**1. Constructor: Bean Instantiated
2. Setter Injection
3. BeanNameAware: setBeanName()
4. BeanFactoryAware: setBeanFactory()
5. BeanPostProcessor BEFORE init
6. @PostConstruct called
7. InitializingBean: afterPropertiesSet()
8. Custom init-method
9. BeanPostProcessor AFTER init
Bean is ready to use
10. @PreDestroy called
11. DisposableBean: destroy()
12. Custom destroy-method
**/

public class MyBean implements BeanNameAware, BeanFactoryAware, InitializingBean, DisposableBean {

    public MyBean() {
        System.out.println("1. Constructor: Bean Instantiated");
    }

    // Dependency Injection
    public void setMessage(String message) {
        System.out.println("2. Setter Injection-->"+message);
    }

    // Aware Interfaces
    @Override
    public void setBeanName(String name) {
        System.out.println("3. BeanNameAware: setBeanName() "+name);
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        System.out.println("4. BeanFactoryAware: setBeanFactory()");
    }
    
  /*  @Component
    public class NotificationService implements BeanFactoryAware {

        private BeanFactory beanFactory;

        @Override
        public void setBeanFactory(BeanFactory beanFactory) {
            this.beanFactory = beanFactory;
        }

        public void send() {

            EmailSender sender =
                    beanFactory.getBean(EmailSender.class);

            sender.sendEmail();
        }
    }*/

    // PostConstruct
    @PostConstruct
    public void postConstruct() {
        System.out.println("6. @PostConstruct called");
    }

    // InitializingBean
    @Override
    public void afterPropertiesSet() {
        System.out.println("7. InitializingBean: afterPropertiesSet()");
    }

    // Custom init method
    public void customInit() {
        System.out.println("8. Custom init-method");
    }

    // PreDestroy
    @PreDestroy
    public void preDestroy() {
        System.out.println("10. @PreDestroy called");
    }

    // DisposableBean
    @Override
    public void destroy() {
        System.out.println("11. DisposableBean: destroy()");
    }

    // Custom destroy method
    public void customDestroy() {
        System.out.println("12. Custom destroy-method");
    }

	public String getMessage() {
		// TODO Auto-generated method stub
		return "Messages";
	}
}
