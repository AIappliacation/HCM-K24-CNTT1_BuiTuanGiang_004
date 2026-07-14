package com.rikkei.refactoring.strategy.notification;

import com.rikkei.refactoring.model.Student;
import com.rikkei.refactoring.model.Course;

public class TelegramNotification implements NotificationStrategy {

    @Override
    public void send(Student student, Course course) {
        System.out.println("Send Telegram message to " + student.getName() + " for course " + course.getName());
    }
}
