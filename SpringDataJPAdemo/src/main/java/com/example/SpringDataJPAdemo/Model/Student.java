package com.example.SpringDataJPAdemo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity

public class Student {
    @Id
    private int rnoll;
    private String name;
    private String gender;
    private String technology;

    public Student(int rnoll, String name, String gender, String technology) {
        this.rnoll = rnoll;
        this.name = name;
        this.gender = gender;
        this.technology = technology;
    }

    public Student() {
    }

    public int getRnoll() {
        return rnoll;
    }

    public void setRnoll(int rnoll) {
        this.rnoll = rnoll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getTechnology() {
        return technology;
    }

    public void setTechnology(String technology) {
        this.technology = technology;
    }
}
