package com.example.SpringDataJPAdemo.Service;

import com.example.SpringDataJPAdemo.Model.Student;
import com.example.SpringDataJPAdemo.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
   StudentRepo studentRepo;

    public List<Student> getAllStudents() {

       return studentRepo.findAll();
    }

    public void addStudent(Student student) {
        studentRepo.save(student);
    }

    public Student getStudentByRoll(int rnoll) {

      return   studentRepo.findById(rnoll).orElse(new Student());
    }

    public void updateStudent(Student student) {
        studentRepo.save(student);
    }

    public void deleteStudent(int rollno) {
        studentRepo.deleteById(rollno);

    }

    public void clearAll() {
        studentRepo.deleteAll(); 
    }

    public List<Student> getByTechnology(String techName) {
        return    studentRepo.findByTechnology(techName);
    }

    public List<Student> getStudentsByGenderAndTech(String gender, String technology) {
        return studentRepo.findByGenderAndTechnology(gender,technology);
    }
}
