package advising.model;

import java.time.LocalDateTime;

public class Appointment {

    private final String appointmentId;
    private final Student student;
    private final Advisor advisor;
    private LocalDateTime dateTime;
    private final AppointmentType type;
    private AppointmentStatus status;
    private final int durationMinutes;

    public Appointment(String appointmentId,
                       Student student,
                       Advisor advisor,
                       LocalDateTime dateTime,
                       AppointmentType type,
                       int durationMinutes) {

        this.appointmentId = appointmentId;
        this.student = student;
        this.advisor = advisor;
        this.dateTime = dateTime;
        this.type = type;
        this.durationMinutes = durationMinutes;
        this.status = AppointmentStatus.BOOKED;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Student getStudent() {
        return student;
    }

    public Advisor getAdvisor() {
        return advisor;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public AppointmentType getType() {
        return type;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Appointment ID: " + appointmentId
                + "\nStudent: " + student.getName()
                + "\nAdvisor: " + advisor.getName()
                + "\nDate and Time: " + dateTime
                + "\nType: " + type
                + "\nDuration: " + durationMinutes + " minutes"
                + "\nStatus: " + status;
    }
}