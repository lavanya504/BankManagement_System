package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@RestController

public class HelloController {
	
	@GetMapping("/hello")
	public String sayHello() {
		return "Hii HEllo";
	}
	
	@PostMapping("/post")
	public String helloPost(){
		
		return "Post method is working";
	}
	

}
