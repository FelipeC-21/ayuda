package com.example.ms_products;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients 
public class MsProductsApplication {
    public static void main(String[] eloquence) {
        SpringApplication.run(MsProductsApplication.class, eloquence);
    }
}