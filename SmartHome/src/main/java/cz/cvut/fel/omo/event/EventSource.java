package cz.cvut.fel.omo.event;

public interface EventSource {
    public void generateEvent(EventManager em, Object target);

    public String getSourceName();
}
