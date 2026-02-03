package com.example.SpringDataJPAdemo.Repo;

import com.example.SpringDataJPAdemo.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student,Integer> {

    List<Student> findByTechnology(String tech);

    @Query(nativeQuery = true,
    value = "Select * from student where gender=:gender and technology=:technology")
    List<Student> findByGenderAndTechnology(@Param("gender") String gender,
                                            @Param("technology") String technology);
}
