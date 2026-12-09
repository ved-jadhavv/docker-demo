package com.example.Docker_Demo.Controller;

import com.example.Docker_Demo.Entity.students;
import com.example.Docker_Demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class studentController {

    @Autowired
    private StudentService stdService;

    @GetMapping("/")
    public List<students> getStudent() {
        return stdService.getstd();

    }

    @PostMapping("/addStudents")
    public students addStudents(@RequestBody students std) {
        return stdService.addStd(std);
    }
}
