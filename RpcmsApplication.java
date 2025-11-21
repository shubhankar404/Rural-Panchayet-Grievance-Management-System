package com.rpcms.Main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {"com.entity.Address","com.entity.user","com.entity.complaint"})
@ComponentScan(basePackages = {"com.index.controller","com.passwordConfig","com.Security","com.user.Controller","com.user.Service","com.user.ServiceImplement","com.userDTO"})
@EnableJpaRepositories(basePackages = {"com.user.repository","com.AddressRepository","com.blockRepository"})

public class RpcmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(RpcmsApplication.class, args);
	}

}
