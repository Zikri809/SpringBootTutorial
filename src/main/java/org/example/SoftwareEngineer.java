package org.example;

import jakarta.persistence.*;

import java.util.Objects;

//this is the database entity class, do not use this to return to client instead use DTO
//thus properly isolate each uses
@Entity
public class SoftwareEngineer {
    //sets our primary key then each attribute is the col in the table
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String techStack;

    @Column(columnDefinition = "TEXT")
    private  String learningPath;


    public SoftwareEngineer(String name, String techStack, String learningPath) {}

    public SoftwareEngineer() {
    }

    public SoftwareEngineer(Integer id, String name, String techStack) {
        this.id = id;
        this.name = name;
        this.techStack = techStack;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTechStack() {
        return techStack;
    }

    public void setTechStack(String techStack) {
        this.techStack = techStack;
    }

    public String getLearningPath() {
        return learningPath;
    }
    public void setLearningPath(String learningPath) {
        this.learningPath = learningPath;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SoftwareEngineer that = (SoftwareEngineer) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(techStack, that.techStack) && Objects.equals(learningPath, that.learningPath);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, techStack, learningPath);
    }
}
