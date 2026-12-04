package advising;

import advising.model.*;
import advising.repository.*;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        String uri = System.getenv("MONGODB_URI");

        if (uri == null || uri.isBlank()) {
            System.out.println("MongoDB connection string is missing.");
            return;
        }

        try (MongoClient client = MongoClients.create(uri)) {

            MongoDatabase database =
                    client.getDatabase("student_advising");

            AppointmentRepository repository =
                    new MongoAppointmentRepository(database);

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

            System.out.println("Appointment saved to MongoDB Atlas.");

            repository.findById("AP001")
                    .ifPresent(System.out::println);

            System.out.println(
                    "\nTotal appointments: "
                    + repository.findAll().size()
            );
        }
    }
}