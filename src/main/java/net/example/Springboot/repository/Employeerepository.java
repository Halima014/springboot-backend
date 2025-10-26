package net.example.Springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import net.example.Springboot.Entity.Employee;

@Repository
public interface Employeerepository extends JpaRepository <Employee, Long> {
	

}
