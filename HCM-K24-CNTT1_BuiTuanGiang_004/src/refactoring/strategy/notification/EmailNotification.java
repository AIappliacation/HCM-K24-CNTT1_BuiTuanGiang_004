package com.rikkei.refactoring.strategy.notification;

import com.rikkei.refactoring.model.Student;
import com.rikkei.refactoring.model.Course;

public class EmailNotification implements NotificationStrategy {

    @Override
    public void send(Student student, Course course) {
        System.out.println("Send Email to " + student.getName() + " for course " + course.getName());
    }
}
