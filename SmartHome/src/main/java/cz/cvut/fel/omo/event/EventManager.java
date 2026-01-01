package cz.cvut.fel.omo.event;

import java.util.List;
import java.util.Map;

public class EventManager {
    private Map<EventType, List<EventHandler>> handlers;
    private List<Event> happenedEvents;

    public EventManager(Map<EventType, List<EventHandler>> handlers) {
        this.handlers = handlers;
    }

    public Event generateEvent(EventSource source, Object target, EventType eventType) {
        List<EventHandler> eventHandlers = handlers.get(eventType);
        Event event = new Event(source, target, eventType, eventHandlers);
        happenedEvents.add(event);
        return event;
        //to do, пока рандом
    }
    public List<Event> getHappenedEvents() {
        return happenedEvents;
    }
    public void setHappenedEvents(List<Event> happenedEvents) {
        this.happenedEvents = happenedEvents;
    }
    public void addEvent(Event event) {
        happenedEvents.add(event);
    }
    public void removeEvent(Event event) {
        happenedEvents.remove(event);
    }
    public void getInstance(){
        //to do
    }
    public void registerHandler(EventType eventType, EventHandler handler){
        //to do
    }
}
