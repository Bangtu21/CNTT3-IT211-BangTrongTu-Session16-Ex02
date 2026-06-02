package spring_boot.session16ex02.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import spring_boot.session16ex02.model.entity.Employee;

import java.util.List;

@RestController
public class EmployeeController {
    @GetMapping("/api/v1/employees")
    public List<Employee> getEmployees() {
        return List.of(
                new Employee(1L, "Bàng Trọng Tú", 15000000.0),
                new Employee(2L, "Nguyễn Trần Bảo Khánh", 18000000.0),
                new Employee(3L, "Nguyễn Tiến Thành", 20000000.0)
        );
    }
}
