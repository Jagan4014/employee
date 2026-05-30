package com.jagana.employee.controller;

import com.jagana.employee.entity.Employees;
import com.jagana.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
     @PostMapping
    public ResponseEntity<Employees> create(@RequestBody Employees emp){
         log.info("POST");
         Employees cre = employeeService.createEmployees(emp);
         return ResponseEntity.status(HttpStatus.CREATED).body(cre);
     }
     @GetMapping
    public ResponseEntity<List<Employees>> getAll() {
         log.info("GET");
         return ResponseEntity.ok(employeeService.getAll());
     }
     @GetMapping("/{id}")
    public ResponseEntity<Employees> getById(@PathVariable Long id){
         log.info("GET /employees/{}",id);
         return ResponseEntity.ok(employeeService.getById(id));
     }
     @PutMapping("/{id}")
    public ResponseEntity<Employees> update(@PathVariable Long id,
                                            @RequestBody Employees emp){
         log.info("PUT /employees/{}",id);
         return ResponseEntity.ok(employeeService.updateBy(id,emp));
     }
     @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
         log.info("DELETE /employees/{}",id);
         employeeService.deleteById(id);
         return ResponseEntity.ok("deleted");
     }
     @GetMapping("/department/{department}")
    public ResponseEntity<List<String>> getBydep(@PathVariable String department){
         log.info("GET /employees/department/{}",department);
         return ResponseEntity.ok(employeeService.getByDepartment(department));
     }
     @GetMapping("/highsalaries")
    public ResponseEntity<List<Employees>> getTop(){
         log.info("GET /employees/highsalaries");
         return ResponseEntity.ok(employeeService.gettopsalary());
     }
}
