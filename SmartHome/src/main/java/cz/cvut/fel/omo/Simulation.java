package cz.cvut.fel.omo;

import cz.cvut.fel.omo.event.EventManager;
import cz.cvut.fel.omo.event.EventSource;

import java.util.List;

public class Simulation {
    private List<EventSource> eventSources;
    private EventManager eventManager;

    public void tick() {
        for (EventSource es : eventSources) {
          es.eventOccuired(eventManager);
        }


    }
}
