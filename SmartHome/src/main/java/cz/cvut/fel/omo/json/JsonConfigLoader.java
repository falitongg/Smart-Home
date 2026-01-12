package cz.cvut.fel.omo.json;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonConfigLoader {

    public static SimulationJsonConfig load(String path) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(
                    new File(path),
                    SimulationJsonConfig.class
            );
        } catch (IOException e) {
            throw new RuntimeException("Cannot load config", e);
        }
    }
}
