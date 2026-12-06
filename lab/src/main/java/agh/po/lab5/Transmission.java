package agh.po.lab5;

import java.util.Objects;

public class Transmission extends Component{

    private int currentGear;
    private final int numberOfGears;
    private final Clutch clutch;

    public Transmission(String brand, float weight,
                        float price, String model,
                        int numberOfGears, Clutch clutch)
    {

        super(brand, weight, price, model);




        if (numberOfGears <= 0) {
            throw new IllegalArgumentException(
                    "Number of gears must be positive");
        }

        this.numberOfGears = numberOfGears;
        this.clutch = Objects.requireNonNull(clutch);
    }
    public Transmission(String brand, float weight,
                        float price, String model) {

        this(brand, weight, price, model, 5,
                new Clutch("Standard", 8, 600, "Standard"));
    }

    public void increaseGear() {
        if (!clutch.isPressed()) {
            throw new IllegalStateException(
                    "Clutch is not pressed");
        }

        if (currentGear < numberOfGears) {
            currentGear++;
        }
    }
    public void decreaseGear() {
        if (!clutch.isPressed()) {
            throw new IllegalStateException(
                    "Clutch is not pressed");
        }

        if (currentGear > 0) {
            currentGear--;
        }
    }
    public void resetGear(){
        currentGear = 0;
    }
    public int getCurrentGear() {
        return currentGear;
    }

    public int getNumberOfGears() {
        return numberOfGears;
    }

    public Clutch getClutch() {
        return clutch;
    }

    public double getCurrentGearRatio() {
        return (double) currentGear / numberOfGears;
    }


}

