public class substring {
    public static String getSubstring(String str,int si,int ei){
        String subStr = "";
        for(int i=si;i<ei;i++){
            subStr += str.charAt(i);
        }
        return subStr;
    }
    public static void main(String[] args) {
        String str = "Navneet Singh";
        // System.out.println(getSubstring(str,0,7));
        System.out.println(str.substring(0,8));
    }
}
