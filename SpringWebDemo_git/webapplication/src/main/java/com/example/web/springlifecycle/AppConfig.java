package com.example.web.springlifecycle;
import org.springframework.context.annotation.*;

@Configuration
public class AppConfig {

    @Bean(initMethod = "customInit", destroyMethod = "customDestroy")
    public MyBean myBean() {
        MyBean bean = new MyBean();
        bean.setMessage("Hello");
        return bean;
    }

    @Bean
    public MyBeanPostProcessor processor() {
        return new MyBeanPostProcessor();
    }
}