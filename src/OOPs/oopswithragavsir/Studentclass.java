package OOPs.oopswithragavsir;

public class Studentclass {
    public static class Students{
        String name;
        int rollno;
        double percent;

    }
    static void main() {
      Students x = new Students();
      x.name="Manowar Alam";
      x.rollno=23;
      x.percent=9.2;
        IO.println(x.name);
    }
}
