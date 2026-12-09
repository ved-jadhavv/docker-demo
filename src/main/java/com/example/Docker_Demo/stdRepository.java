package com.example.Docker_Demo;

import com.example.Docker_Demo.Entity.students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface stdRepository extends JpaRepository<students,Integer> {

}
