package OOPs.constructor;

public class Student {
    static void main() {
        Students s1= new Students();
        s1.Name="Manaowar Alam";
        s1.Age=34;
        s1.Rollno=34;
        s1.CollegeName="Ambaaalika Mc";

        // constructor => To Creating An Object


        IO.println(s1.Name);
        IO.println(s1.Rollno);
        IO.println(s1.Age);
        IO.println(s1.CollegeName);


    }
}
class Students{
    //instance variable have default value
    String Name;
    int Age;
    int Rollno;
    String CollegeName;

    void markattendence(){ //instance Method
        IO.println("markattendence for student"+Name);
    }
}
