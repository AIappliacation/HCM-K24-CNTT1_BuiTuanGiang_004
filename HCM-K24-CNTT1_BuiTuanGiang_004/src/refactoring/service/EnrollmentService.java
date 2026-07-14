package com.rikkei.refactoring.service;

import com.rikkei.refactoring.model.Student;
import com.rikkei.refactoring.model.Course;
import com.rikkei.refactoring.model.Enrollment;
import com.rikkei.refactoring.strategy.discount.DiscountFactory;
import com.rikkei.refactoring.strategy.payment.PaymentFactory;
import com.rikkei.refactoring.strategy.notification.NotificationStrategy;

public class EnrollmentService {

    private final DiscountFactory discountFactory;
    private final PaymentFactory paymentFactory;
    private final NotificationStrategy notification;
    private final AccessService accessService;

    public EnrollmentService(
            DiscountFactory discountFactory,
            PaymentFactory paymentFactory,
            NotificationStrategy notification,
            AccessService accessService) {

        this.discountFactory = discountFactory;
        this.paymentFactory = paymentFactory;
        this.notification = notification;
        this.accessService = accessService;
    }

    public Enrollment enroll(
            Student student,
            Course course,
            String coupon,
            String paymentType) {

        double fee = discountFactory
                .getStrategy(coupon)
                .calculate(course.getPrice());

        paymentFactory
                .getStrategy(paymentType)
                .pay(fee);

        accessService.grant(student, course);

        notification.send(student, course);

        return new Enrollment(student, course, fee);
    }
}
