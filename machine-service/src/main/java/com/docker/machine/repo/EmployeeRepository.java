package com.docker.machine.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.docker.machine.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Native SELECT query
    @Query(value = "SELECT * FROM employees WHERE id = :id", nativeQuery = true)
    Employee findEmployeeById(@Param("id") Long id);
}
