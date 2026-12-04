package advising.model;

import java.time.LocalDateTime;

public class AppointmentBuilder {

    private String appointmentId;
    private Student student;
    private Advisor advisor;
    private LocalDateTime dateTime;
    private AppointmentType type;
    private int durationMinutes;

    public AppointmentBuilder id(String id) {
        this.appointmentId = id;
        return this;
    }

    public AppointmentBuilder student(Student student) {
        this.student = student;
        return this;
    }

    public AppointmentBuilder advisor(Advisor advisor) {
        this.advisor = advisor;
        return this;
    }

    public AppointmentBuilder dateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
        return this;
    }

    public AppointmentBuilder type(AppointmentType type) {
        this.type = type;
        return this;
    }

    public AppointmentBuilder duration(int durationMinutes) {
        this.durationMinutes = durationMinutes;
        return this;
    }

    public Appointment build() {

        if (appointmentId == null || student == null
                || advisor == null || dateTime == null
                || type == null || durationMinutes <= 0) {

            throw new IllegalStateException(
                    "Appointment information is incomplete.");
        }

        return new Appointment(
                appointmentId,
                student,
                advisor,
                dateTime,
                type,
                durationMinutes
        );
    }
}