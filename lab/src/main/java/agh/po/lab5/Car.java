package agh.po.lab5;

import java.util.Objects;

public class Car {
    private final Engine engine;
    private final Transmission transmission;
    private final Positionxy position;
    private boolean turnedOn;
    private double maxSpeed = 180.0;
    private String model = "Standard";
    private String registration = "";

    public Car(Engine engine, Transmission transmission) {
        this(engine, transmission, new Positionxy());
    }

    public Car(Engine engine, Transmission transmission,
               Positionxy position) {

        this.engine = Objects.requireNonNull(engine);
        this.transmission = Objects.requireNonNull(transmission);
        this.position = Objects.requireNonNull(position);
        this.turnedOn = engine.getRPM() > 0;
    }
    public Car() {
        this(
                new Engine("BMW", 120, 4000, "2.0"),
                new Transmission("ZF", 45, 2500, "5-speed",
                        5, new Clutch("LUK", 8, 600, "Standard"))
        );
    }



    public Clutch getClutch() {
        return transmission.getClutch();
    }


    public void turnOn() {
        engine.start();
        turnedOn = true;
    }

    public void turnOff() {
        engine.stop();
        transmission.resetGear();
        turnedOn = false;
    }

    public Engine getEngine() {
        return engine;
    }

    public Transmission getTransmission() {
        return transmission;
    }

    public Positionxy getPosition() {
        return position;
    }

    public boolean isTurnedOn() {
        return turnedOn;
    }

    public float getWeight() {
        return engine.getWeight()
                + transmission.getWeight()
                + getClutch().getWeight();
    }


    public double getSpeed() {
        if (!turnedOn || getClutch().isPressed()) {
            return 0;
        }

        return maxSpeed * engine.getRPM()
                / engine.getMaxRPM()
                * transmission.getCurrentGearRatio();
    }
    public double getMaxSpeed() {
        return maxSpeed;
    }


    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }
    public Car(Engine engine,
               Transmission transmission,
               Positionxy position,
               String model,
               String registration,
               double maxSpeed) {

        this(engine, transmission, position);

        this.model = Objects.requireNonNull(model);
        this.registration = Objects.requireNonNull(registration);
        this.maxSpeed = maxSpeed;
    }
}
