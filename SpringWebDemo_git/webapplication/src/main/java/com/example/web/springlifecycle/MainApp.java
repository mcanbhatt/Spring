package com.example.web.springlifecycle;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        MyBean bean = context.getBean(MyBean.class);

        System.out.println("*******************************************"
        		+ "\nBean is ready to use ----" +bean.getMessage());

        context.close(); // triggers destroy lifecycle
    }
}