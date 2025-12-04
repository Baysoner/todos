package com.example.todos.logging;

import org.springframework.aop.support.AopUtils;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Component
public class CustomLoggingScanner implements ApplicationRunner {

    private final ApplicationContext context;

    public CustomLoggingScanner(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(org.springframework.boot.ApplicationArguments args) {
        System.out.println("=== Methods with @CustomLogging ===");

        String[] beanNames = context.getBeanDefinitionNames();
        for (String beanName : beanNames) {
            Object bean = context.getBean(beanName);
            Class<?> beanClass = AopUtils.getTargetClass(bean);
            if (beanClass == null) continue;

            for (Method method : beanClass.getDeclaredMethods()) {
                if (method.isAnnotationPresent(CustomLogging.class)) {
                    System.out.println(beanClass.getName() + "#" + method.getName());
                }
            }
        }

        System.out.println("=== End of @CustomLogging methods list ===");
    }
}