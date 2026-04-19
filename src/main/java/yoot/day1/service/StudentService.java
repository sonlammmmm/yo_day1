package yoot.day1.service;

import yoot.day1.domain.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();
}
