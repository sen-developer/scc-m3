package org.example.sccm3.m3l8.dao;

import lombok.SneakyThrows;
import org.example.sccm3.m3l8.ds.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.util.List;

@Repository
public class EmployeeDao {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void deleteAllEmployees(){
        int numberOfDeletedRows = jdbcTemplate.update("delete from employee");
        System.out.println("Employees deleted, number of deleted rows: " + numberOfDeletedRows);
    }

    public void saveEmployee(Employee employee){
        if(employee.getId() < 0){
            throw new IllegalArgumentException("Employee id should be greater than 0");
        }

        int numberOfRecordsInserted = jdbcTemplate.update(
                """
                        insert into employee(employee_id, first_name, last_name, email, phone_number, hire_date, salary)
                                                values (?, ?, ?, ?, ?, ?, ?)
                        """,
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getHireDate(),
                employee.getSalary()
        );

        if(numberOfRecordsInserted == 1){
            System.out.println("Save employee [%d]".formatted(employee.getId()));
        }else {
            throw new IllegalArgumentException("Expected 1 record to be inserted, instead retrieved [%d] number of records inserted".formatted(numberOfRecordsInserted));
        }
    }


    public List<Employee> findAllEmployees() {
        return jdbcTemplate.query("select employee_id, first_name, last_name, email, phone_number, hire_date, salary from employee", this::mapEmployee);
    }

    @SneakyThrows
    private Employee mapEmployee(ResultSet resultSet, int i) {
        return new Employee(
                resultSet.getInt("employee_id"),
                resultSet.getString("first_name"),
                resultSet.getString("last_name"),
                resultSet.getString("email"),
                resultSet.getString("phone_number"),
                resultSet.getDate("hire_date"),
                resultSet.getFloat("salary")
        );
    }
}
