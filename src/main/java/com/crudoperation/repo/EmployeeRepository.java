package com.crudoperation.repo;

import org.springframework.data.repository.CrudRepository;

import com.crudoperation.entity.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

}
