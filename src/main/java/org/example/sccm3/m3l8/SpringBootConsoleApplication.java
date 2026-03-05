package org.example.sccm3.m3l8;

import org.example.sccm3.m3l8.dao.EmployeeDao;
import org.example.sccm3.m3l8.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootConsoleApplication implements CommandLineRunner {


    private EmployeeService employeeService;

    @Autowired
    public void setEmployeeService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringBootConsoleApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
       try {
           employeeService.saveEmployeesWithoutTransaction();
       }
       catch (Exception e) {
           System.out.println("Exception during saving employees: " + e.getMessage());
       }

       employeeService.printEmployees();
       employeeService.deleAllEmployees();

       try {
           employeeService.saveEmployeesInTransaction();
       }catch (Exception e){
           System.out.println("Exception during saving employees: " + e.getMessage());
       }

        employeeService.printEmployees();
        employeeService.deleAllEmployees();
    }
}
