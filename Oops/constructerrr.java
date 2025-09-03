// package Oops;

public class constructerrr {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Anu Singh";
        s1.roll = 345;
        s1.password = "yara";
        System.out.println(s1.name);

        s1.marks[0]=45;
        s1.marks[1]=55;
        s1.marks[2]=65;

        Student s2 = new Student(s1);
        s2.password = "yaru";
        s1.marks[1]=100;


        for (int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i]);
        }


        // Student s2 = new Student(432);
        // System.out.println(s2.roll);
        // Student s3 = new Student();
    }
}

class Student{
    String name;
    int roll;
    String password;
    int marks[];

    // Shallow Copy Constructer

    // Student(Student s1){
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.marks=s1.marks;
    // }


    // Shallow Copy Constructer
    Student(Student s1){
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for (int i = 0; i < marks.length; i++) {
            this.marks[i]=s1.marks[i];
        }
    }
    // NonPerameterized Constructer
    Student(){
        marks = new int[3]; 
        System.out.println("constructer is called...");
    }

    // Perameterized Constructer
    Student(String name){
        marks = new int[3];
        this.name=name;
    }
    Student(int roll){
        marks = new int[3];
        this.roll = roll;
    }
}
