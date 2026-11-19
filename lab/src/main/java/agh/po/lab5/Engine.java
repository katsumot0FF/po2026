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

    public int ignite(){
        for(int i=0;i<=1000;i+=100){
            System.out.println("------>");
            System.out.println(i);


        }
        return 0;
    }
}
