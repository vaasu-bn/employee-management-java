
package com.security.employeemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.security.employeemanagement.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
