package com.crudoperation;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import com.crudoperation.entity.Employee;
import com.crudoperation.repo.EmployeeRepository;

//@SpringBootTest
@DataJpaTest
public class CrudOperationsApplicationTests {
	
	@Autowired
	EmployeeRepository employeeRepository;

	
	@Test
	public void saveEmployee() {
		Employee e = new Employee();
		e.setName("mike");
		e.setEmail("mike@gmail.com");
		e.setMobile("8989898989");
		employeeRepository.save(e);
	}
	
}
