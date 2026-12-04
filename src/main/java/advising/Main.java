package advising;

import advising.model.*;
import advising.repository.*;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        AppointmentRepository repository =
                new InMemoryAppointmentRepository();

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

        repository.save(appointment);

        System.out.println("Appointment saved.");

        repository.findById("AP001")
                .ifPresent(System.out::println);

        System.out.println(
                "\nTotal appointments: "
                + repository.findAll().size()
        );
    }
}