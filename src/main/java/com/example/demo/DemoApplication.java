package com.example.demo;

import com.example.demo.services.UUIDGeneratorService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class DemoApplication {

	public static void main(String[] args) {
        ApplicationContext context =SpringApplication.run(DemoApplication.class, args);
        print(context);
	}

    public static void print(ApplicationContext context){
        UUIDGeneratorService uuidservice=context.getBean(UUIDGeneratorService.class);
        String uuid1=uuidservice.getUUID();
        System.out.println(uuid1);
    }

}
