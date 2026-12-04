package advising.strategy;

public class GraduationPlanningStrategy
        implements AppointmentStrategy {

    @Override
    public int getDurationMinutes() {
        return 60;
    }
}