package com.kosmik.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

	@GetMapping("/getHelloWorld")
	public String getHelloWorld() {
		return "Hello World";
	}
}
