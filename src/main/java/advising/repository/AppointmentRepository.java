package advising.repository;

import advising.model.Appointment;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    void save(Appointment appointment);

    Optional<Appointment> findById(String appointmentId);

    List<Appointment> findAll();
}