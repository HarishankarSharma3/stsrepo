package com.codeWithharry.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codeWithharry.entity.Emp;
import com.codeWithharry.service.EmpService;
@RestController
@RequestMapping("/api/emps")
public class EmpController {

    @Autowired
    private EmpService empService;

    @PostMapping
    public Emp createUser(@RequestBody Emp emp) {
        return empService.createUser(emp);
    }

    @GetMapping
    public List<Emp> getAllUsers() {
        return empService.getAllUsers();
    }

    @GetMapping("/{id}")
    public Emp getUserById(@PathVariable Long id) {
        return empService.getUserById(id);
    }

    @PutMapping
    public Emp updateUser(@RequestBody Emp emp) {
        return empService.updateUser(emp);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
    }
}
