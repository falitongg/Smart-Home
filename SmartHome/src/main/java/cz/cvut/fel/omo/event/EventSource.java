package cz.cvut.fel.omo.event;

public interface EventSource {
    public void generateEvent(EventType eventType, Object target);
    public int getSourceId();
    public String getSourceName();
}
