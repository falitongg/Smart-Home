package cz.cvut.fel.omo.event;

import cz.cvut.fel.omo.entity.people.HouseholdMember;

import java.util.List;

public class Event {
    private boolean handled;
    private HouseholdMember handledBy;
    private List<EventHandler> handlers;
    private EventSource source;
    private Object target;
    private EventType eventType;

    public Event(EventSource source, Object target, EventType eventType, List<EventHandler> handlers) {
        this.source = source;
        this.target = target;
        this.eventType = eventType;
        this.handlers = handlers;
        this.handled = false;
        this.handledBy = null;
    }
    public EventType getEventType() {return eventType; }
    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }
    public HouseholdMember getHandledBy() {return handledBy; }
    public void setHandledBy(HouseholdMember handledBy) {this.handledBy = handledBy;}
    public List<EventHandler> getHandlers() {return handlers;}

    public void setHandlers(List<EventHandler> handlers) {this.handlers = handlers;}

    public boolean isHandled() {return handled;}

    public void setHandled(boolean handled) {this.handled = handled;}
    public EventSource getSource() {
        return source;
    }
    public void setSource(EventSource source) {this.source = source;}
    public Object getTarget() {return target;}
    public void setTarget(Object target) { this.target = target;}
    public void markHandled(){
        //to do
    }
}