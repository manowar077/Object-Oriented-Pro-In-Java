package OOPs.constructor;

public class  constructorDemo {
    static void main() {
        car car=new car();

        car car1 = new car("tmc","white",120);// creation of object
//        car1.speed=100;   //instance variable
//        car1.brand= "Tata";
//        car1.color="red";
        car1.drive();

        //car3
        car car3 =new car("hyd","grey",230);
//        car3.brand="byd";
//        car3.speed=300;
//        car3.color="white";
        car3.drive();
//      accept the value from geter
        IO.println( car3.getSpeed());
        car3.setSpeed(566);
    }
}
class car {
    String brand;
    String color;
    int speed;
    String stop;

    public car (String brand,String colcr,int speed){
        IO.println("constructor called !");
        this.brand=brand;
        this.color=colcr;
        this.speed=speed;
    }
    public car() {};
    public car(String brand) {
        this(brand, "green", 74);
    }
    public void drive(){

        IO.println(brand + " is driving at " +speed+ "color of cr is "+color);
    }

    //Getter and seter
    public int getSpeed() {

        return speed;
    }

    public void setSpeed(int speed) {

        this.speed = speed;
    }
}
