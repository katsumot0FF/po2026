package agh.po.lab5;

public class Transmission extends Component{
    public Transmission(String brand, float weight, float price, String model){
        super(brand,weight,price,model);
    }
    private int currentGear;
    private int numberOfGears;
    private Clutch clutch;
    int Base_gear = 0;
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

}

