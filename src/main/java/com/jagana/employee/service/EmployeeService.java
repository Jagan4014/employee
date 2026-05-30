package com.jagana.employee.service;

import com.jagana.employee.entity.Employees;
import com.jagana.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public Employees createEmployees(Employees emp) {
        log.info("name:{},email:{} ", emp.getName(), emp.getEmail());
        Optional<Employees> exist = employeeRepository.findByEmail(emp.getEmail());
        if(exist.isPresent()){
            log.warn("email already exists:{}",emp.getEmail());
            throw new RuntimeException("duplicate email:{}"+emp.getEmail());
        }
        Employees creates=employeeRepository.save(emp);
        log.info("assign id:{}",creates.getId());
        return creates;
    }
    public List<Employees> getAll(){
        List<Employees> all=employeeRepository.findAll()
                .stream().sorted(Comparator.comparing(Employees::getName))
                .collect(Collectors.toList());
        log.info("total:{}",all.size());
        return all;
    }
    public Employees getById(Long id){
        log.info("call employee id:{}",id);
        Employees call=employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("such id doesn't exists:{}"+id));
        log.info("employee name:{}",call.getName());
        return call;
    }
    public Employees updateBy(Long id,Employees up){
        log.info("get employee:{}",id);
        return employeeRepository.findById(id).map(ex -> {
            ex.setName(up.getName());
            ex.setDepartment(up.getDepartment());
            return employeeRepository.save(ex);
        }).orElseThrow(() -> {
            log.warn("id not found can't update id:{}",id);
                 return new RuntimeException("enter existing id only:{}"+id);
        });
    }
    public void deleteById(Long id){
        log.info("delete id:{}",id);
        employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("id not found:{}"+id));
         employeeRepository.deleteById(id);
         log.info("deleted:{}",id);
    }
    public List<String> getByDepartment(String department){
        log.info("get department:{}",department);
        return employeeRepository.findBydepartment(department)
                .stream().filter(e->e.getDepartment().equalsIgnoreCase(department))
                .map(d->d.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }
    public List<Employees> gettopsalary(){
        return employeeRepository.findAll().stream()
                .sorted(Comparator.comparingDouble(Employees::getSalary).reversed())
                .limit(3).collect(Collectors.toList());
    }
}
