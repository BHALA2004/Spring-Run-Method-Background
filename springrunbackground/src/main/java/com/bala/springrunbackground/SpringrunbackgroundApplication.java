package com.bala.springrunbackground;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan
public class SpringrunbackgroundApplication{

	public static void main(String[] args) {
		ConfigurableApplicationContext configurableApplicationContext = SpringApplication.run(StartApp2.class, args);
        College2 college2 = configurableApplicationContext.getBean(College2.class);
        college2.display();
        College3 college3Bean = configurableApplicationContext.getBean(College3.class);
        college3Bean.display();
        College college = configurableApplicationContext.getBean(College.class);
        college.display();


	}


    @Bean
    public College3 college3(){
        return new College3();
    }
}
