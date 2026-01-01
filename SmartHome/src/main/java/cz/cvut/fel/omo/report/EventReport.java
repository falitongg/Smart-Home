package cz.cvut.fel.omo.report;

import cz.cvut.fel.omo.event.Event;
import cz.cvut.fel.omo.event.EventSource;
import cz.cvut.fel.omo.event.EventType;

import java.util.List;

public class EventReport extends Report {
    private List<Event> happenedEvents;
    public EventReport(List<Event> happenedEvents) {
        this.happenedEvents = happenedEvents;
    }

    public List<Event> getEventsByHandledByType(Object handledBy) {
//        return happenedEvents.stream()
//                .filter(event -> event.getHandler().getClass().equals(handlerType))
//                .toList();
        return null;
    }
public List<Event> getEventsBySource(EventSource source) {
//        return happenedEvents.stream()
//                .filter(event -> event.getSource().equals(source))
//                .toList();
        return null;
}
public List<Event> getEventsByType(EventType type) {
//        return happenedEvents.stream()
//                .filter(event -> event.getEventType().equals(type))
//                .toList();
        return null;
}
    @Override
    public String generateReport() {
        return "Event Report";
    }

}
