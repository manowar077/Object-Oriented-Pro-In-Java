package OOPs.oopswithragavsir;

public class Studentclass {
    public static class Students{
        String name;
        int rollno;
        double percent;

        public int getRollno(){
            return rollno;
        }
        public void setRollno(int x){
            rollno=x;
        }

    }
    public static void fun(String y){
        IO.println(y);
        return ;
    }
    static void main() {
      Students x = new Students();
      x.name="Manowar Alam";
      x.rollno=23;
      x.percent=9.2;
      String y="Amit killor";
      fun(y);
        IO.println(x.name);
        IO.println(x.getRollno());
    }
}
