package agh.po.lab5;

public class Engine extends Component {
    public Engine(String brand,float weight,float price,String model){
        super(brand,weight,price,model);
    }
    int rpm = 0;
    int capacity;
    int cylinder;
    int hp;
    int torqueNm;

    public void start(){
        rpm = 1000;
        System.out.println(rpm);
        }

    public void stop(){
        rpm = 0;
        System.out.println(rpm);

    }
    public void increaseRPM(int value){
        rpm += 500;
        System.out.println("The rpm are increasing and is now at: "+rpm);

    }
    public void decreaseRPM(int value){
        if(rpm > 500){
            rpm = rpm - 500;
        }
        System.out.println("The rpm are decreasing and is now at: "+rpm);

    }
    public int getRPM(){
        return rpm;
    }

    public int getMaxRPM(){
        return 0;
    }



    }

