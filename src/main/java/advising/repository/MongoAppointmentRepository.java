package advising.repository;

import advising.model.*;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.ReplaceOptions;
import org.bson.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Filters.eq;

public class MongoAppointmentRepository
        implements AppointmentRepository {

    private final MongoCollection<Document> collection;

    public MongoAppointmentRepository(MongoDatabase database) {
        this.collection = database.getCollection("appointments");
    }

    @Override
    public void save(Appointment appointment) {

        Document document = new Document(
                "_id", appointment.getAppointmentId())
                .append("studentId",
                        appointment.getStudent().getStudentId())
                .append("studentName",
                        appointment.getStudent().getName())
                .append("advisorId",
                        appointment.getAdvisor().getAdvisorId())
                .append("advisorName",
                        appointment.getAdvisor().getName())
                .append("dateTime",
                        appointment.getDateTime().toString())
                .append("type",
                        appointment.getType().name())
                .append("status",
                        appointment.getStatus().name())
                .append("durationMinutes",
                        appointment.getDurationMinutes());

        collection.replaceOne(
                eq("_id", appointment.getAppointmentId()),
                document,
                new ReplaceOptions().upsert(true)
        );
    }

    @Override
    public Optional<Appointment> findById(String appointmentId) {

        Document document = collection.find(
                eq("_id", appointmentId)).first();

        if (document == null) {
            return Optional.empty();
        }

        return Optional.of(toAppointment(document));
    }

    @Override
    public List<Appointment> findAll() {

        List<Appointment> appointments = new ArrayList<>();

        for (Document document : collection.find()) {
            appointments.add(toAppointment(document));
        }

        return appointments;
    }

    private Appointment toAppointment(Document document) {

        Student student = new Student(
                document.getString("studentId"),
                document.getString("studentName")
        );

        Advisor advisor = new Advisor(
                document.getString("advisorId"),
                document.getString("advisorName")
        );

        Appointment appointment = new Appointment(
                document.getString("_id"),
                student,
                advisor,
                LocalDateTime.parse(
                        document.getString("dateTime")),
                AppointmentType.valueOf(
                        document.getString("type")),
                document.getInteger("durationMinutes")
        );

        appointment.setStatus(
                AppointmentStatus.valueOf(
                        document.getString("status"))
        );

        return appointment;
    }
}