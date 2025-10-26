package net.example.Springboot.service.impl;

import org.springframework.stereotype.Service;

import net.example.Springboot.Controller.EmployeeController;
import net.example.Springboot.Entity.Employee;
import net.example.Springboot.repository.Employeerepository;
import net.example.Springboot.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	
	private Employeerepository employeeRepository;
	
	
	
	public EmployeeServiceImpl(Employeerepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}



	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}



	@Override
	public EmployeeController saveEmployee(EmployeeController employee) {
		// TODO Auto-generated method stub
		return null;
	}

}
