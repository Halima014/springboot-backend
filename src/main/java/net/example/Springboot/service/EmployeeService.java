package net.example.Springboot.service;

import net.example.Springboot.Controller.EmployeeController;
import net.example.Springboot.Entity.Employee;

public interface EmployeeService {
	EmployeeController saveEmployee(EmployeeController employee);

}
