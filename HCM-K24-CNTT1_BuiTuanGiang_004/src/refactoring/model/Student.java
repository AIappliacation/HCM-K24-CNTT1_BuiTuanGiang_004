package com.rikkei.refactoring.model;

import java.util.HashSet;
import java.util.Set;

public class Student {
    private String id;
    private String name;
    private Set<String> accessCourses = new HashSet<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void addAccess(String courseId) {
        accessCourses.add(courseId);
    }

    public Set<String> getAccessCourses() {
        return accessCourses;
    }
}
