package yoot.day1.service.impl;

import org.springframework.stereotype.Service;
import yoot.day1.domain.entity.Student;
import yoot.day1.repository.StudentRepository;
import yoot.day1.service.StudentService;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public List<Student> findAll() {
        return studentRepository.findAll();
    }
}
