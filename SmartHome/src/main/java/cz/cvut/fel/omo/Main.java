package cz.cvut.fel.omo;


public class Main {
    public static void main(String[] args) {
        SimulationConfig config = new SimulationConfig();

        Simulation simulation = config.createSimulation();
        simulation.run(1);

        // reporty
    }
}
