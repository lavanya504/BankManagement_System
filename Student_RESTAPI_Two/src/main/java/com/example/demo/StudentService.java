package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	@Autowired
	private StudentRepository repo;
	
	public Student save(Student s) {
        return repo.save(s);
    }
	
	public List<Student> getAll()
	{
		return repo.findAll();
	}
	
	public Student getById(int id)
	{
		return repo.findById(id).orElse(null);
	}
	
    public void delete(int id)
    {
    	 repo.deleteById(id);
    }

}
