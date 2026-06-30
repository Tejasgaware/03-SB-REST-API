package com.tejas.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tejas.dto.Employee;

@RestController
public class EmployeeRestController 
{
	
	@GetMapping(value=("/customer"), produces=("application/json") )
	public ResponseEntity<Employee> getEmployee(@RequestParam String Name, @RequestParam Integer Id,@RequestParam String Mail)
	{
		System.out.println(Name);
		
		Employee e= new Employee();
		
		e.setEmpName(Name);
		e.setEmpId(Id);
		e.setEmpMail(Mail);
		
		
		return new ResponseEntity<Employee>(e, HttpStatus.OK);
		
	}
	
	

}
