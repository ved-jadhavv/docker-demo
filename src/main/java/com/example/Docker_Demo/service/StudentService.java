package com.example.Docker_Demo.service;

import com.example.Docker_Demo.Entity.students;
import com.example.Docker_Demo.stdRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class StudentService {

    @Autowired
    private stdRepository repo;

    public List<students> getstd() {
        return repo.findAll();
    }

    public students addStd(students std) {
        return repo.save(std);
    }
}
