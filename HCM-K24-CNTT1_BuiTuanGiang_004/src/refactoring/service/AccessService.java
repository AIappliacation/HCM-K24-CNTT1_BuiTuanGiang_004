package com.rikkei.refactoring.service;

import com.rikkei.refactoring.model.Student;
import com.rikkei.refactoring.model.Course;

public class AccessService {

    public void grant(Student student, Course course) {
        student.addAccess(course.getId());
    }

}
