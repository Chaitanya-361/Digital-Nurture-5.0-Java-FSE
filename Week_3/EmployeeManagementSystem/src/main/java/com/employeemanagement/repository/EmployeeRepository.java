package com.employeemanagement.repository;

import com.employeemanagement.entity.Employee;
import com.employeemanagement.projection.EmployeeNameEmailProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Derived Query Method
    List<Employee> findByDepartmentId(Long departmentId);
    
    // Custom @Query
    @Query("SELECT e FROM Employee e WHERE e.name LIKE %:name%")
    List<Employee> findByNameContaining(@Param("name") String name);
    
    // Named Query usage
    Employee findByEmailNamed(@Param("email") String email);
    
    // Pagination & Sorting
    Page<Employee> findAll(Pageable pageable);
    
    // Projection
    @Query("SELECT e.name AS name, e.email AS email FROM Employee e")
    List<EmployeeNameEmailProjection> findAllProjectedBy();
}
