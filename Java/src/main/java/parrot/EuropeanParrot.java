package parrot;

public class EuropeanParrot extends Parrot {

    public EuropeanParrot() {    }

    @Override
    public String getCry() {
        return "Sqoork!";
    }

    @Override
    public double getSpeed() {
        return getBaseSpeed();
    }
}
