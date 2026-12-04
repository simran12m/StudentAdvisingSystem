package advising;

import advising.model.*;
import advising.repository.*;
import advising.service.AppointmentService;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {

        String uri = System.getenv("MONGODB_URI");

        if (uri == null || uri.isBlank()) {
            System.out.println("MongoDB connection string is missing.");
            return;
        }

        try (MongoClient client = MongoClients.create(uri);
             Scanner scanner = new Scanner(System.in)) {

            AppointmentRepository repository =
                    new MongoAppointmentRepository(
                            client.getDatabase("student_advising"));

            AppointmentService service =
                    new AppointmentService(repository);

            Student[] students = {
                    new Student("S001", "Alice"),
                    new Student("S002", "Emma")
            };

            Advisor[] advisors = {
                    new Advisor("A001", "John"),
                    new Advisor("A002", "Sarah")
            };

            while (true) {

                System.out.println("\n====================================");
                System.out.println(" STUDENT ADVISING APPOINTMENT SYSTEM");
                System.out.println("====================================");
                System.out.println("1. Book appointment");
                System.out.println("2. View appointments");
                System.out.println("3. Reschedule appointment");
                System.out.println("4. Cancel appointment");
                System.out.println("5. Complete appointment");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                String choice = scanner.nextLine();

                try {

                    switch (choice) {

                        case "1" -> {

                            System.out.println("1. Alice");
                            System.out.println("2. Emma");
                            System.out.print("Select student: ");

                            int studentIndex =
                                    Integer.parseInt(scanner.nextLine()) - 1;

                            System.out.println("1. John");
                            System.out.println("2. Sarah");
                            System.out.print("Select advisor: ");

                            int advisorIndex =
                                    Integer.parseInt(scanner.nextLine()) - 1;

                            System.out.println("1. Course planning");
                            System.out.println("2. Graduation planning");
                            System.out.print("Select appointment type: ");

                            String typeChoice = scanner.nextLine();

                            AppointmentType type = switch (typeChoice) {
                                case "1" -> AppointmentType.COURSE_PLANNING;
                                case "2" -> AppointmentType.GRADUATION_PLANNING;
                                default -> throw new IllegalArgumentException(
                                        "Invalid appointment type.");
                            };

                            LocalDateTime dateTime = readDate(scanner);

                            Appointment appointment =
                                    service.bookAppointment(
                                            students[studentIndex],
                                            advisors[advisorIndex],
                                            dateTime,
                                            type);

                            System.out.println("\nBooking successful!");
                            System.out.println(appointment);
                        }

                        case "2" -> {

                            var appointments = service.viewAppointments();

                            if (appointments.isEmpty()) {
                                System.out.println("No appointments found.");
                            }

                            for (Appointment appointment : appointments) {
                                System.out.println("\n--------------------");
                                System.out.println(appointment);
                            }
                        }

                        case "3" -> {

                            System.out.print("Enter appointment ID: ");
                            String id = scanner.nextLine();

                            LocalDateTime newDate = readDate(scanner);

                            service.rescheduleAppointment(id, newDate);

                            System.out.println("Appointment rescheduled.");
                        }

                        case "4" -> {

                            System.out.print("Enter appointment ID: ");
                            String id = scanner.nextLine();

                            service.cancelAppointment(id);

                            System.out.println("Appointment cancelled.");
                        }

                        case "5" -> {

                            System.out.print("Enter appointment ID: ");
                            String id = scanner.nextLine();

                            service.completeAppointment(id);

                            System.out.println("Appointment completed.");
                        }

                        case "6" -> {
                            System.out.println("Goodbye!");
                            return;
                        }

                        default ->
                                System.out.println("Invalid menu choice.");
                    }

                } catch (RuntimeException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private static LocalDateTime readDate(Scanner scanner) {

        System.out.print("Enter date and time (yyyy-MM-dd HH:mm): ");

        return LocalDateTime.parse(scanner.nextLine(), FORMAT);
    }
}