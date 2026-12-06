package agh.po.lab5;

public class Car {
    private Engine engine;
    private Transmission transmission;
    private Positionxy position;
    public void turnOn() {
        engine.start();
    }
    public void turnOff() {
        engine.stop();
        transmission.resetGear();
    }


}
