package com.docker.machine.controller;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.docker.machine.entity.Employee;
import com.docker.machine.service.EmployeeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/machine/api/v1")
@RequiredArgsConstructor
@Slf4j
public class MachineController {
	
	private final EmployeeService employeeService;

	@GetMapping("/getMachineResponse")
	public String getResponse() {
		log.info("In MachineController :: getResponse()");
		return "Machine Response";
	}

	@GetMapping("/getIpAddress")
	public Map<String, String> info() throws UnknownHostException {
		Map<String, String> response = new HashMap<>();
		response.put("hostname", InetAddress.getLocalHost().getHostName());
		response.put("ip_Address", InetAddress.getLocalHost().getHostAddress());
		response.put("task", System.getenv("HOSTNAME"));
		return response;
	}
	
	@PostMapping("/saveEmployee")
	public Employee saveEmployee(@RequestBody Employee emp){
		return employeeService.saveEmployee(emp);
	}
	
	@GetMapping("/getEmployeeById/{empId}")
	public Employee getEmployeeById(@PathVariable Long empId){
		log.info("In MachineController :: getEmployeeById()  empId:{}", empId);
		return employeeService.findById(empId);
	}
	
	@GetMapping("/getEmployees")
	public List<Employee> getEmployees(){
		log.info("In MachineController :: getEmployees()");
		return employeeService.findAllEmployees();
	}

}