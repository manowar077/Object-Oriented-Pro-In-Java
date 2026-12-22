package OOPs;

public class final_keyword {
    static void main() {
        Random r1=new Random();
        IO.println(r1.Pi);
        IO.println(r1.li);

    }
}

//why main is static in java
//In Java, the main() method is static because JVM needs to call the main method without creating an object of the class.
class Random{
   static  final double Pi=3.14;
    final double li;

    Random(){
        this.li=3.15;
    }
}
