package net.javaguide.demo.repository;

import net.javaguide.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // all Curd methods
    

}
