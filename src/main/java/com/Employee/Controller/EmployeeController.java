package com.Employee.Controller;

import com.Employee.Entity.EmployeeEntity;
import com.Employee.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService emp;

    @PostMapping("/create")
    public String createEmployee(@RequestBody EmployeeEntity employee) {
        try{
            emp.createEmployee(employee);
            return "Employee created successfully";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeEntity> getEmployeeById(@PathVariable Long id) {
        EmployeeEntity employee = emp.getEmployeeById(id);
        if (employee != null) {
            return ResponseEntity.ok(employee);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeEntity> updateEmployee(@PathVariable long id,@RequestBody EmployeeEntity employee){
        EmployeeEntity update=emp.updateEmployee(id,employee);
        if(update !=null){
            return ResponseEntity.ok(update);
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable long id){
        if(emp.deleteEmployee(id)){
            return "Employee deleted successfully";
        }
        else {
            return "Employee not found";
        }
    }

    @GetMapping("/all")
    public List<EmployeeEntity> getAllEmployee(){
        return emp.getAllEmployee();
    }
}
