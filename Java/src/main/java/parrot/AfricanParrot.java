package parrot;

public class AfricanParrot extends Parrot{

    private final int numberOfCoconuts;

    public AfricanParrot(int numberOfCoconuts) {
        this.numberOfCoconuts = numberOfCoconuts;
    }

    @Override
    public String getCry() {
        return "Sqaark!";
    }

    @Override
    public double getSpeed() {
        return Math.max(0, getBaseSpeed() - getLoadFactor() * getNumberOfCoconuts());
    }

    private int getNumberOfCoconuts() {
        return numberOfCoconuts;
    }

    private double getLoadFactor() {
        return 9.0;
    }
}
