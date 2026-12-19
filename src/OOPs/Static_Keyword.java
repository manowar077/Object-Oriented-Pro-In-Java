package OOPs;
//9static keyword
public class Static_Keyword {
    static void main() {
      Student s1=new Student("Aditya",27,96);
      Student s2=new Student("Kaif",25,95);

      Student.college="IIT Dhanbad";

        IO.println(s1.name+ ","+s1.age+","+s1.rollno+","+Student.college);
    }
}
class Student{
    String name;
    int age;
    int rollno;
    static String college;

    Student(String name,int age,int rollnumber){
        this.name=name;
        this.age=age;
        this.rollno=rollno;
    }

    //static block
    static{
        college="IIT Dholakpur";
    }



}
