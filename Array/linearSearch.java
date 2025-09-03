public class linearSearch {
    public static int linear_search(int num[],int key) {
        for (int i = 0; i <num.length; i++) {
            if (num[i]==key) {
                return i;
            }
        }
        return -1;
    }
     public static void main(String[] args) {
        int num[]={2,4,6,8,10,12,14};
        String menu[]={"dosa","samosha","chhole","ice-cream"};
        int key=8;
        if (menu[0].equals("dosa")){
            System.out.println("yes,you are right."); 
        }else
            System.out.println("Oops you are wrong.");

        int index=linear_search(num, key);
        if(index==-1){
            System.out.println("NOT found");
        }else{
            System.out.println("key is at index: "+index);
        }
    }
}