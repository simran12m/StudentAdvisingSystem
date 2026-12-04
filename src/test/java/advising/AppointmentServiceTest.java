package advising;

import advising.model.*;
import advising.repository.InMemoryAppointmentRepository;
import advising.service.AppointmentService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentServiceTest {

    private AppointmentService service;
    private Student student;
    private Advisor advisor;
    private LocalDateTime dateTime;

    @BeforeEach
    void setUp() {
        service = new AppointmentService(
                new InMemoryAppointmentRepository());

        student = new Student("S001", "Alice");
        advisor = new Advisor("A001", "John");
        dateTime = LocalDateTime.now().plusDays(5);
    }

    @Test
    void testSuccessfulBooking() {

        Appointment appointment = service.bookAppointment(
                student, advisor, dateTime,
                AppointmentType.COURSE_PLANNING);

        assertEquals(AppointmentStatus.BOOKED,
                appointment.getStatus());

        assertEquals(30, appointment.getDurationMinutes());

        assertEquals(1, service.viewAppointments().size());
    }

    @Test
    void testGraduationPlanningDuration() {

        Appointment appointment = service.bookAppointment(
                student, advisor, dateTime,
                AppointmentType.GRADUATION_PLANNING);

        assertEquals(60, appointment.getDurationMinutes());
    }

    @Test
    void testOverlappingBookingRejected() {

        service.bookAppointment(
                student, advisor, dateTime,
                AppointmentType.COURSE_PLANNING);

        Student anotherStudent = new Student("S002", "Emma");

        assertThrows(IllegalStateException.class, () ->
                service.bookAppointment(
                        anotherStudent, advisor,
                        dateTime.plusMinutes(15),
                        AppointmentType.COURSE_PLANNING));

        assertEquals(1, service.viewAppointments().size());
    }

    @Test
    void testRescheduleAppointment() {

        Appointment appointment = service.bookAppointment(
                student, advisor, dateTime,
                AppointmentType.COURSE_PLANNING);

        LocalDateTime newDate = dateTime.plusDays(1);

        service.rescheduleAppointment(
                appointment.getAppointmentId(), newDate);

        assertEquals(newDate,
                service.viewAppointments().get(0).getDateTime());
    }

    @Test
    void testCancelAppointment() {

        Appointment appointment = service.bookAppointment(
                student, advisor, dateTime,
                AppointmentType.COURSE_PLANNING);

        service.cancelAppointment(
                appointment.getAppointmentId());

        assertEquals(AppointmentStatus.CANCELLED,
                service.viewAppointments().get(0).getStatus());
    }

    @Test
    void testCompleteAppointment() {

        Appointment appointment = service.bookAppointment(
                student, advisor, dateTime,
                AppointmentType.COURSE_PLANNING);

        service.completeAppointment(
                appointment.getAppointmentId());

        assertEquals(AppointmentStatus.COMPLETED,
                service.viewAppointments().get(0).getStatus());
    }

    @Test
    void testCancelledAppointmentCannotBeRescheduled() {

        Appointment appointment = service.bookAppointment(
                student, advisor, dateTime,
                AppointmentType.COURSE_PLANNING);

        service.cancelAppointment(
                appointment.getAppointmentId());

        assertThrows(IllegalStateException.class, () ->
                service.rescheduleAppointment(
                        appointment.getAppointmentId(),
                        dateTime.plusDays(1)));
    }

    @Test
    void testPastBookingRejected() {

        assertThrows(IllegalArgumentException.class, () ->
                service.bookAppointment(
                        student, advisor,
                        LocalDateTime.now().minusDays(1),
                        AppointmentType.COURSE_PLANNING));
    }
}