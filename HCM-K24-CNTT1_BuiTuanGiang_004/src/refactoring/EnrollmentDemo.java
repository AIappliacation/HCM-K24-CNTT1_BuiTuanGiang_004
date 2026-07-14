package com.rikkei.refactoring;

import com.rikkei.refactoring.model.*;
import com.rikkei.refactoring.strategy.discount.*;
import com.rikkei.refactoring.strategy.payment.*;
import com.rikkei.refactoring.strategy.notification.*;
import com.rikkei.refactoring.service.*;

import java.util.Arrays;
import java.util.List;

public class EnrollmentDemo {

    public static void main(String[] args) {
        // 1. Initialize discount strategies and factory
        List<DiscountStrategy> discountStrategies = Arrays.asList(
                new EarlyBirdDiscount(),
                new AlumniDiscount(),
                new BlackFridayDiscount(),
                new NoDiscount()
        );
        DiscountFactory discountFactory = new DiscountFactory(discountStrategies);

        // 2. Initialize payment strategies and factory
        List<PaymentStrategy> paymentStrategies = Arrays.asList(
                new StripePayment(),
                new BankTransferPayment(),
                new MomoPayment()
        );
        PaymentFactory paymentFactory = new PaymentFactory(paymentStrategies);

        // 3. Initialize access service
        AccessService accessService = new AccessService();

        // 4. Initialize notification strategy (e.g. EmailNotification)
        NotificationStrategy emailNotification = new EmailNotification();

        // 5. Initialize EnrollmentService (with EmailNotification)
        EnrollmentService enrollmentServiceEmail = new EnrollmentService(
                discountFactory,
                paymentFactory,
                emailNotification,
                accessService
        );

        // Define mock student and course
        Student student = new Student("S101", "Bui Tuan Giang");
        Course course = new Course("C202", "Advanced Java Refactoring", 1000000.0);

        System.out.println("=== Test Case 1: EarlyBird discount, Stripe payment, Email notification ===");
        Enrollment enroll1 = enrollmentServiceEmail.enroll(student, course, "EARLYBIRD", "STRIPE");
        System.out.println("Result fee: " + enroll1.getFee());
        System.out.println("Student has access to C202? " + student.getAccessCourses().contains("C202"));
        System.out.println();

        // 6. Change Notification to Telegram (TelegramNotification) without changing EnrollmentService class definition
        NotificationStrategy telegramNotification = new TelegramNotification();
        EnrollmentService enrollmentServiceTelegram = new EnrollmentService(
                discountFactory,
                paymentFactory,
                telegramNotification,
                accessService
        );

        System.out.println("=== Test Case 2: Black Friday discount, Momo payment, Telegram notification ===");
        Student student2 = new Student("S102", "Alex Nguyen");
        Enrollment enroll2 = enrollmentServiceTelegram.enroll(student2, course, "BLACK_FRIDAY", "MOMO");
        System.out.println("Result fee: " + enroll2.getFee());
        System.out.println("Student2 has access to C202? " + student2.getAccessCourses().contains("C202"));
        System.out.println();

        System.out.println("=== Test Case 3: No discount, Bank Transfer payment, Telegram notification ===");
        Student student3 = new Student("S103", "Marie Curie");
        Enrollment enroll3 = enrollmentServiceTelegram.enroll(student3, course, "INVALID_COUPON", "BANK_TRANSFER");
        System.out.println("Result fee: " + enroll3.getFee());
        System.out.println("Student3 has access to C202? " + student3.getAccessCourses().contains("C202"));
        System.out.println();
    }
}
