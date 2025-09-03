public class interfacee {
    public static void main(String[] args) {
        Queen q = new Queen();
        q.moves();
    }
}
interface ClassPlayer{
    void moves();
}
class Queen implements ClassPlayer{
    public void moves(){
        System.out.println("left,right,up,down,diagonal(in 4 directions)");
    }
}
class Rook implements ClassPlayer{
    public void moves(){
        System.out.println("left,right,up,down");
    }
}
class King implements ClassPlayer{
    public void moves(){
        System.out.println("left,right,up,down,diagonal(by 1 step)");
    }
}
