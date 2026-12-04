package advising.strategy;

public class CoursePlanningStrategy
        implements AppointmentStrategy {

    @Override
    public int getDurationMinutes() {
        return 30;
    }
}