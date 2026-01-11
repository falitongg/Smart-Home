package cz.cvut.fel.omo.event;

import java.util.*;

public class EventManager implements Iterable<Event> {
    private static EventManager instance;
    private Map<EventType, List<EventHandler>> handlers;
    private List<Event> happenedEvents;

    private EventManager() {
        handlers = new HashMap<EventType, List<EventHandler>>();
        happenedEvents = new ArrayList<>();
    }
    @Override
    public Iterator<Event> iterator() {
        return happenedEvents.iterator();
    }

    public Event generateEvent(EventSource source, Object target, EventType eventType) {
        Event event = new Event(source, target, eventType);
        addEvent(event);
        return event;
    }
    public void dispatchEvent(Event event) {
        List<EventHandler> candidates = handlers.get(event.getEventType());

        if (candidates == null || candidates.isEmpty()) {
            return; // nikdo neumí řešit
        }

        candidates.stream()
                .filter(h -> h.canHandle(event))
                .filter(EventHandler::isAvailable)
                .max(Comparator.comparingInt(h -> h.getPriority(event)))
                .ifPresent(handler -> {
                    handler.handle(event);
                    event.setHandledBy(handler);
                    event.setHandledAt(java.time.LocalDateTime.now());
                    event.setHandled(true);
                });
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
    public static EventManager getInstance(){
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }
    public void registerHandler(EventType eventType, EventHandler handler){
        handlers
                .computeIfAbsent(eventType, k -> new ArrayList<>())
                .add(handler);
    }
}
