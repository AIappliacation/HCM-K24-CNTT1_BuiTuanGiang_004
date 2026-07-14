package com.rikkei.refactoring.strategy.notification;

import com.rikkei.refactoring.model.Student;
import com.rikkei.refactoring.model.Course;

public interface NotificationStrategy {

    void send(Student student, Course course);
}
