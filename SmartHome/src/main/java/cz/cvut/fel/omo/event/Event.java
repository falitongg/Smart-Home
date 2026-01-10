package cz.cvut.fel.omo.event;

import cz.cvut.fel.omo.entity.people.HouseholdMember;

import java.time.LocalDateTime;
import java.util.List;

public class Event {
    private boolean handled;
    private  EventHandler handledBy;
    private final EventSource source;
    private final Object target;
    private final EventType eventType;
    private LocalDateTime handledAt;

    public Event(EventSource source, Object target, EventType eventType) {
        this.source = source;
        this.target = target;
        this.eventType = eventType;
        this.handled = false;
        this.handledBy = null;
        this.handledAt = null;
    }
    public EventType getEventType() {return eventType; }

    public EventHandler getHandledBy() {return handledBy; }
    public void setHandledBy(EventHandler handledBy) {this.handledBy = handledBy;}
    public void setHandledAt(LocalDateTime handledAt) {this.handledAt = handledAt;}
    public boolean isHandled() {return handled;}

    public void setHandled(boolean handled) {this.handled = handled;}
    public EventSource getSource() {
        return source;
    }

    public Object getTarget() {return target;}

    public void markHandled(){
        //to do
    }
}