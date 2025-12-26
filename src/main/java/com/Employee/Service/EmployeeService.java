package com.Employee.Service;

import com.Employee.Entity.EmployeeEntity;
import com.Employee.Repositoy.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class EmployeeService {

    @Autowired
    private EmployeeRepository emp;

    public void createEmployee(EmployeeEntity employee) {
        if(emp.existsByEmail(employee.getEmail())){
            throw new RuntimeException("Employee with this email already exists");
        }
        emp.save(employee);
    }

    public EmployeeEntity getEmployeeById(Long id) {

        return emp.findById(id).orElse(null);
    }

    public EmployeeEntity updateEmployee(Long id,EmployeeEntity employeeEntity){
        EmployeeEntity existingemployee=emp.findById(id).orElse(null);
        if(existingemployee !=null){
            existingemployee.setName(employeeEntity.getName());
            existingemployee.setEmail(employeeEntity.getEmail());
            existingemployee.setDepartment(employeeEntity.getDepartment());
            existingemployee.setSalary(employeeEntity.getSalary());
            return emp.save(existingemployee);
        }else {
            return (null);
        }
    }

    public boolean deleteEmployee(Long id) {
        if (emp.existsById(id)) {
            emp.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    public List<EmployeeEntity> getAllEmployee(){
        return emp.findAll();
    }
}
