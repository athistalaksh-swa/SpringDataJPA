package com.example.SpringDataJPAdemo.Controller;

import com.example.SpringDataJPAdemo.Model.Student;
import com.example.SpringDataJPAdemo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping("/students")
    public List<Student> getAllStudent(){
       return studentService.getAllStudents();
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return "Student Added...";
    }

   @GetMapping("/students/{rnoll}")
    public Student getStudentByRollno(@PathVariable("rnoll") int roll){
       return studentService.getStudentByRoll(roll);
   }

   @PutMapping("/students")
    public String updateStudentById(@RequestBody Student student){
        studentService.updateStudent(student);
        return "Updated";
    }
    @DeleteMapping("/students/{rnoll}")
    public String deleteById(@PathVariable int rnoll){
        System.out.println("rnoll "+rnoll);
        studentService.deleteStudent(rnoll);
        return "Deleted..";
    }

    @DeleteMapping("/students/clear")
    public String clearAll(){
        studentService.clearAll();
        return "Cleared..";
    }
    //Declaring Custom Methods
    @GetMapping("/students/tech/{techName}")
    public List<Student> getByTechnology(@PathVariable String techName){
       return studentService.getByTechnology(techName);
    }

    //Native Query
    @PostMapping("/students/filter")
    public List<Student> getStudentsByGenderAndTech(@Param("gender") String gender,
                                                    @Param("technology") String technology){
      return   studentService.getStudentsByGenderAndTech(gender,technology);

    }
}
