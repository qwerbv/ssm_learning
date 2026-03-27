package org.example.service;

import org.example.pojo.Student;

import java.util.List;

public interface StudentService {
    //查询所有学员数据
    List<Student> findAll();
}
