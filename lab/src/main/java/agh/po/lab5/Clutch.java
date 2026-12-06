package agh.po.lab5;

public class Clutch extends Component {
    public Clutch(String brand,float weight,float price,String model){
        super(brand,weight,price,model);
    }
    private boolean pressed = false;

    public void press() {
        pressed = true;
    }

    public void release() {
        pressed = false;
    }

    public boolean isPressed() {
        return pressed;
    }
}
