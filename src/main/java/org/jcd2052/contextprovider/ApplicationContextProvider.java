package org.jcd2052.contextprovider;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@Getter
@AllArgsConstructor
public enum ApplicationContextProvider {
    APPLICATION_CONTEXT_PROVIDER(new ClassPathXmlApplicationContext("classpath:bean-config.xml"));

    private final ApplicationContext applicationContext;
}