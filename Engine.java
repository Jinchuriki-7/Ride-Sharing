/**
 * Engine class demonstrates Composition (Concept 10: Composition).
 * A Vehicle owns its Engine; the Engine is created inside the Vehicle and cannot exist independently.
 */
public class Engine {
    private String engineType;
    private int horsePower;
    private boolean isRunning;

    public Engine(String engineType, int horsePower) {
        this.engineType = engineType;
        this.horsePower = horsePower;
        this.isRunning = false;
    }

    public void start() {
        this.isRunning = true;
    }

    public void stop() {
        this.isRunning = false;
    }

    public String getEngineType() {
        return engineType;
    }

    public int getHorsePower() {
        return horsePower;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public String getEngineSpecs() {
        return engineType + " (" + horsePower + " HP)";
    }
}
