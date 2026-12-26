package parrot;

public class NorwegianBlueParrot extends Parrot{

    private final double voltage;
    private final boolean isNailed;

    public NorwegianBlueParrot(double voltage, boolean isNailed) {
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    private double getVoltage() {
        return voltage;
    }

    private boolean isNailed() {
        return isNailed;
    }

    @Override
    public String getCry() {
        return getVoltage() > 0 ? "Bzzzzzz" : "...";
    }

    @Override
    public double getSpeed() {
        return (isNailed()) ? 0 : getBaseSpeed(getVoltage());
    }

    private double getBaseSpeed(double voltage) {
        return Math.min(24.0, voltage * getBaseSpeed());
    }
}
