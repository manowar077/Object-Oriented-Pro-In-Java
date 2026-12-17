package OOPs.constructor;

public class Student {
    static void main() {
        Students s1= new Students();


        IO.println(s1.Name);
        IO.println(s1.Rollno);
        IO.println(s1.Age);
        IO.println(s1.CollegeName);


    }
}
class Students{
    String Name;
    int Age;
    int Rollno;
    String CollegeName;
}
