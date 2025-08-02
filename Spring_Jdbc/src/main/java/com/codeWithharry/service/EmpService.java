package com.codeWithharry.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codeWithharry.entity.Emp;
import com.codeWithharry.repo.EmpRepository;

@Service
public class EmpService {
    @Autowired
    private EmpRepository empRepository;

    public Emp createUser(Emp emp) {
        return empRepository.insert(emp);
    }

    public List<Emp> getAllUsers() {
        return empRepository.findAll();
    }

    public Emp getUserById(Long id) {
        return empRepository.findById(id);
    }

    public Emp updateUser(Emp emp) {
        return empRepository.update(emp);
    }

    public void deleteUser(Long id) {
        empRepository.deleteById(id);
    }
}


