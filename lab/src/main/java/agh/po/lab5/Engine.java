
package agh.po.lab5;

public class Engine extends Component {

    private int rpm = 0;
    private final int maxRPM;

    int capacity;
    int cylinder;
    int hp;
    int torqueNm;

    public Engine(String brand, float weight,
                  float price, String model) {

        this(brand, weight, price, model, 6000);
    }

    public Engine(String brand, float weight,
                  float price, String model, int maxRPM) {

        super(brand, weight, price, model);

        if (maxRPM <= 0) {
            throw new IllegalArgumentException(
                    "Maximum RPM must be positive");
        }

        this.maxRPM = maxRPM;
    }

    public void start() {
        rpm = Math.min(1000, maxRPM);
    }

    public void stop() {
        rpm = 0;
    }

    public void increaseRPM(int value) {

        if (value < 0) {
            throw new IllegalArgumentException(
                    "RPM change cannot be negative");
        }

        rpm += Math.min(value, maxRPM - rpm);
    }

    public void decreaseRPM(int value) {

        if (value < 0) {
            throw new IllegalArgumentException(
                    "RPM change cannot be negative");
        }

        rpm = Math.max(0, rpm - value);
    }

    public int getRPM() {
        return rpm;
    }

    public int getMaxRPM() {
        return maxRPM;
    }
}
