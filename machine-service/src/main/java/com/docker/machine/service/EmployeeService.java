package com.docker.machine.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.docker.machine.entity.Employee;
import com.docker.machine.repo.EmployeeRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee findById(Long id) {
    	log.info("In EmployeeService::findById(). id:{}", id);
        return employeeRepository.findEmployeeById(id);
    }

	public List<Employee> findAllEmployees() {
		return employeeRepository.findAll();
	}
}
