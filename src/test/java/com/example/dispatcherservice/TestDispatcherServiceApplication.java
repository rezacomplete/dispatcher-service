package com.example.dispatcherservice;

import org.springframework.boot.SpringApplication;
import org.springframework.cloud.stream.binder.test.TestChannelBinderConfiguration;

public class TestDispatcherServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(DispatcherServiceApplication::main)
				.with(TestChannelBinderConfiguration.class)
				.run(args);
	}
}
