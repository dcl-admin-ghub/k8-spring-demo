package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

	
	@Value("${NAME}")
	private String name;
	
	@GetMapping("/health")
	public String getHealth()
	{
		return "Hai "+name;
	}
	
}
