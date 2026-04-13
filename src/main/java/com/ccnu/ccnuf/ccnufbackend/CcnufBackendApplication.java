package com.ccnu.ccnuf.ccnufbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.ccnu.ccnuf.ccnufbackend"})
public class CcnufBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(CcnufBackendApplication.class, args);
    }

}
