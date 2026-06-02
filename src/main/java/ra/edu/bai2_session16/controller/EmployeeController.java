package ra.edu.bai2_session16.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.bai2_session16.model.Employee;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getEmployees() {
        return List.of(
                new Employee(1, "Nguyen Van A", "Developer"),
                new Employee(2, "Tran Thi B", "Designer"),
                new Employee(3, "Le Van C", "Manager")
        );
    }
}

