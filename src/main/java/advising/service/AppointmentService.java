package advising.service;

import advising.model.*;
import advising.repository.AppointmentRepository;
import advising.strategy.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class AppointmentService {

    private final AppointmentRepository repository;

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }

    public Appointment bookAppointment(
            Student student,
            Advisor advisor,
            LocalDateTime dateTime,
            AppointmentType type) {

        AppointmentStrategy strategy;

        if (type == AppointmentType.COURSE_PLANNING) {
            strategy = new CoursePlanningStrategy();
        } else {
            strategy = new GraduationPlanningStrategy();
        }

        int duration = strategy.getDurationMinutes();

        validateDate(dateTime);

        checkAvailability(student, advisor, dateTime,
                duration, null);

        Appointment appointment = new AppointmentBuilder()
                .id(UUID.randomUUID().toString())
                .student(student)
                .advisor(advisor)
                .dateTime(dateTime)
                .type(type)
                .duration(duration)
                .build();

        repository.save(appointment);

        return appointment;
    }

    public List<Appointment> viewAppointments() {
        return repository.findAll();
    }

    public void rescheduleAppointment(
            String id, LocalDateTime newDateTime) {

        Appointment appointment = findAppointment(id);

        validateStatus(appointment);
        validateDate(newDateTime);

        checkAvailability(
                appointment.getStudent(),
                appointment.getAdvisor(),
                newDateTime,
                appointment.getDurationMinutes(),
                id
        );

        appointment.setDateTime(newDateTime);
        repository.save(appointment);
    }

    public void cancelAppointment(String id) {

        Appointment appointment = findAppointment(id);

        validateStatus(appointment);

        appointment.setStatus(AppointmentStatus.CANCELLED);
        repository.save(appointment);
    }

    public void completeAppointment(String id) {

        Appointment appointment = findAppointment(id);

        validateStatus(appointment);

        appointment.setStatus(AppointmentStatus.COMPLETED);
        repository.save(appointment);
    }

    private Appointment findAppointment(String id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Appointment not found."));
    }

    private void validateStatus(Appointment appointment) {

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new IllegalStateException(
                    "Only booked appointments can be modified.");
        }
    }

    private void validateDate(LocalDateTime dateTime) {

        if (!dateTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Appointment must be in the future.");
        }
    }

    private void checkAvailability(
            Student student,
            Advisor advisor,
            LocalDateTime start,
            int duration,
            String excludedId) {

        LocalDateTime end = start.plusMinutes(duration);

        for (Appointment existing : repository.findAll()) {

            if (existing.getAppointmentId().equals(excludedId)
                    || existing.getStatus() != AppointmentStatus.BOOKED) {
                continue;
            }

            boolean sameAdvisor = existing.getAdvisor()
                    .getAdvisorId().equals(advisor.getAdvisorId());

            boolean sameStudent = existing.getStudent()
                    .getStudentId().equals(student.getStudentId());

            LocalDateTime existingStart = existing.getDateTime();

            LocalDateTime existingEnd = existingStart.plusMinutes(
                    existing.getDurationMinutes());

            boolean overlap = start.isBefore(existingEnd)
                    && end.isAfter(existingStart);

            if ((sameAdvisor || sameStudent) && overlap) {
                throw new IllegalStateException(
                        "Student or advisor is already booked.");
            }
        }
    }
}