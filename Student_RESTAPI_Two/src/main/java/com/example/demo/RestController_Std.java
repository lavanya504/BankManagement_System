package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/Students")
public class RestController_Std {
	
	@Autowired
	private StudentService service;
	
	@PostMapping
	public Student create(@RequestBody Student s) {
		return service.save(s);
		
	}
	@GetMapping
	public List<Student> getAll()
	{
		return service.getAll();
	}
	
	@GetMapping("/{id}")
	public Student getById(@PathVariable int id)
	{
		return service.getById(id);
	}

	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable int id)
	{
		 service.delete(id);
	}

}