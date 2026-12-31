package com.csemomin.fixedassets;

import org.springframework.boot.SpringApplication;

public class TestSpringErpFixedAssetsApplication {

	public static void main(String[] args) {
		SpringApplication.from(SpringErpFixedAssetsApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
