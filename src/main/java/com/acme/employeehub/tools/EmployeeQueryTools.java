package com.acme.employeehub.tools;

import com.acme.employeehub.dto.EmployeeDto;
import com.acme.employeehub.service.EmployeeService;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeQueryTools {

    private final EmployeeService employeeService;

    public EmployeeQueryTools(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Tool("Get the employee count by country")
    public List<EmployeeDto> getEmployeeCountByCountry(@P("The name of the country, e.g., India, USA") String country) {
        return employeeService.getEmployeesByCountry(country);
    }

    @Tool("Get the total employee count")
    public Long getTotalEmployeeCount() {
        return employeeService.getEmployeeCount();
    }

    @Tool("Get the list of employee")
    public List<EmployeeDto> getEmployees() {
        return employeeService.getAllEmployees(0, 10);
    }


    @Tool("Get the employee Maximum salary by country")
    public List<EmployeeDto> getEmployeeMaxSalaryByCountry() {
        return employeeService.findHighestPaidEmployeesByLocationAndDepartment();
    }

}
