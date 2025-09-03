// Given a route containing 4 directions (E,W,N,S), Find the shortest path to reach destination.
//  "WNEENESENNN"


public class shortestPath {
    public static float findPath(String str){
        int n = str.length();
        int x=0,y=0;

        for(int i=0;i<n;i++){
            if (str.charAt(i)=='N') {
                y++;
            }
            else if (str.charAt(i)=='S') {
                y--;
            }
            else if (str.charAt(i)=='E') {
                x++;
            }
            else if (str.charAt(i)=='W') {
                x--;
            }
        }
        int X2=x*x;
        int Y2=y*y;
        return (float)Math.sqrt(X2+Y2);
    }
    public static void main(String[] args) {
        String str = "WNEENESENNN";
        System.out.println(findPath(str));
    }
}
