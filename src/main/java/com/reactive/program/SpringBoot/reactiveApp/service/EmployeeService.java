package com.reactive.program.SpringBoot.reactiveApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.reactive.program.SpringBoot.reactiveApp.dao.EmployeeDAO;
import com.reactive.program.SpringBoot.reactiveApp.dto.Employee;

import reactor.core.publisher.Flux;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeDAO empDao;
	
	
	
public List<Employee> getAllEmployees() {
		
		return empDao.getAllEmp();
	}



public Flux<Employee> getAllEmployeesStream() {
	// TODO Auto-generated method stub
	 return empDao.getAllEmpStream();
}
	
}
