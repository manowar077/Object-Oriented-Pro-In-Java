package OOPs;

public class final_keyword {
    static void main() {
        Random r1=new Random();
        IO.println(r1.Pi);
        IO.println(r1.li);

    }
}
class Random{
    final double Pi=3.14;
    final double li;

    Random(){
        this.li=3.15;
    }
}
