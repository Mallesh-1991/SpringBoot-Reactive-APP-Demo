package com.reactive.program.SpringBoot.reactiveApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reactive.program.SpringBoot.reactiveApp.dto.Employee;
import com.reactive.program.SpringBoot.reactiveApp.service.EmployeeService;

import reactor.core.publisher.Flux;



@RestController
public class EmployeeController {

    @Autowired
	EmployeeService empService;

    @RequestMapping("/employees")
	public List<Employee> getEmployeeData()  {
    	
		System.out.println("getEmployeeData .......");
		return empService.getAllEmployees();
	}
    
    @RequestMapping(value="/empStream",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	public Flux<Employee> getEmployeeDataStream()  {
		System.out.println("getEmployeeData ");

		return empService.getAllEmployeesStream();
	}
	
    
    
    
	
	
}
