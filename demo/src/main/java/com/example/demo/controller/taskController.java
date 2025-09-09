package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Task;
import com.example.demo.repository.TaskRepo;

@RestController
@RequestMapping
public class taskController {
	
	@Autowired 
	private TaskRepo taskRepo;
	
	@PostMapping
	public Task addTask(@RequestBody Task task) {
		return taskRepo.save(task);
	}
	
}
