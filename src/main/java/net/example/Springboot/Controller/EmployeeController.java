package net.example.Springboot.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.example.Springboot.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	
	private EmployeeService employeeservice;

	public EmployeeController(EmployeeService employeeservice) {
		super();
		this.employeeservice = employeeservice;
	}
	
	//build create employee repository;
	public ResponseEntity<EmployeeController> saveemployee(@RequestBody EmployeeController employee){
		return new ResponseEntity<EmployeeController>(employeeservice.saveEmployee(employee), HttpStatus.CREATED);
		
	}

}
