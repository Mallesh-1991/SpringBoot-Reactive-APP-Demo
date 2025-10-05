package com.reactive.program.SpringBoot.reactiveApp.dao;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.stereotype.Component;

import com.reactive.program.SpringBoot.reactiveApp.dto.Employee;

import reactor.core.publisher.Flux;

@Component
public class EmployeeDAO {

	
	public static void delay(int i) {
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	public List<Employee> getAllEmp(){
		
		 return IntStream.rangeClosed(1, 10)
				 .peek(i->System.out.println("Counting:"+i))
				 .peek(EmployeeDAO::delay)
		         .mapToObj(i-> new Employee(i,"Empployee"+i))
		         .collect(Collectors.toList());
		
	}



	public Flux<Employee> getAllEmpStream() {
		
		return	Flux.range(1, 10)
		.doOnNext(i->System.out.println("Counting:"+i))
		.delayElements(Duration.ofSeconds(1))
		.map(i-> new Employee(i,"Empployee"+i));
		//.collect(Collectors.toList());
		
		
		
	
	}
	
	
	
}
