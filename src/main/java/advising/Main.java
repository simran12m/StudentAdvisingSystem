package advising;

import advising.model.*;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        Student student = new Student("S001", "Alice");

        Advisor advisor = new Advisor("A001", "John");

        Appointment appointment = new Appointment(
                "AP001",
                student,
                advisor,
                LocalDateTime.of(2026, 12, 10, 10, 0),
                AppointmentType.COURSE_PLANNING,
                30
        );

        System.out.println("Student Advising Appointment System");
        System.out.println(appointment);
    }
}