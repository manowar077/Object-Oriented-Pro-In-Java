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
    public static void fun(Students x){
        IO.println(x.name);
        return ;
    }
    static void main() {
      Students x = new Students();
      x.name="Manowar Alam";
      x.rollno=23;
      x.percent=9.2;
      fun(x);
        IO.println(x.name);
        IO.println(x.getRollno());
    }
}
