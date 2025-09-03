// package Oops;

public class Basicoops {
    public static void main(String[] args) {

        Pen p1 = new Pen();

// #######  Before using get and set  ##########

        // p1.setColor("blue");
        // System.out.println(p1.color);
        // p1.setTip(5);
        // System.out.println(p1.tip);
        // // p1.setColor("green");
        // p1.color="yellow";
        // System.out.println(p1.color);

        // Account Myacc = new Account();
        // Myacc.username = "Anusingh";
        // System.out.println(Myacc.username);
        // Myacc.setPassword(1234);

        p1.setColor("white");
        System.out.println(p1.getColor());
        p1.setTip(8);
        System.out.println(p1.getTip());
        p1.setColor("pink");
        System.out.println(p1.getColor());



    }
}

// class Account{
//     public String username;
//     private int password;
//     public void setPassword(int pwd){
//         password = pwd;
//     }
// }

class Pen{
    private String color;
    private int tip;

    String getColor(){
        return this.color;
    }
    int getTip(){
        return this.tip;
    }

    void setColor(String newColor){
        this.color = newColor;
    }

    void setTip(int tip){
        this.tip = tip;
    }
}

// class Student {
//     String name;
//     int age;
//     float percentage;

//     void per(int phy,int che,int maths){
//         percentage = (phy+che+maths)/3;
//     }
// }

