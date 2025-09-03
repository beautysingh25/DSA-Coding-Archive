class Kuwait{
    int n ;

    void say(){
        System.out.println("plz");
    }
}
public class ClassTopic {
    class bolo{
        static void come() {
            System.out.println("yara");
        }
    }
    static void  fun1() {
        System.out.println("mahi");
    }
     static void fun2() {
        System.out.println("anu");
    }
    public static void main(String[] args) {
        System.out.println("hello");
        fun1();
        fun2();
        Kuwait k = new Kuwait();
        k.say();
        bolo.come();
    }
}
