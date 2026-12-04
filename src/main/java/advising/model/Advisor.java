package advising.model;

public class Advisor {

    private final String advisorId;
    private final String name;

    public Advisor(String advisorId, String name) {
        this.advisorId = advisorId;
        this.name = name;
    }

    public String getAdvisorId() {
        return advisorId;
    }

    public String getName() {
        return name;
    }
}