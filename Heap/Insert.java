import java.util.*;

public class Insert {
    ArrayList<Integer> arr = new ArrayList<>();

    public void add(int data){
        //add at last idx
        arr.add(data);

        int x = arr.size() - 1; // child idx
        int par = (x-1)/2; // parent idx

        while (x > 0 && arr.get(x) < arr.get(par)) { //O(logn)
            //swap
            int temp = arr.get(x);
            arr.set(x, arr.get(par));
            arr.set(par, temp);

            //update idx
            x = par;
            par = (x-1)/2;
        }
    }
    private void heapify(int i) {
        int left = (2*i)+1;
        int right = (2*i)+2;
        int minIdx = i;

        if (left < arr.size() && arr.get(minIdx) > arr.get(left)) {
            minIdx = left;
        }
        if (right < arr.size() && arr.get(minIdx) > arr.get(right)) {
            minIdx = right;
        }

        if (minIdx != i) {
            int temp = arr.get(i);
            arr.set(i, arr.get(minIdx));
            arr.set(minIdx, temp);

            heapify(minIdx);
        }

    }
    public int remove(){
        if (arr.isEmpty()) {
            return -1;
        }
        int data = arr.get(0);

        //step 1 = swap 1st and last
        int temp = arr.get(0);
        arr.set(0, arr.get(arr.size()-1));
        arr.set(arr.size()-1, temp);

        //step 2 = delete last
        arr.remove(arr.size()-1);

        // heapify
        heapify(0);
        return data;

    }
    public void printHeap(){
        System.out.println(arr);
    }
    public static void main(String[] args) {
        Insert heap = new Insert();
        heap.add(2);
        heap.add(3);
        heap.add(4);
        heap.add(5);
        heap.add(10);
        heap.add(1);

        heap.printHeap(); // heap sort- O(nlogn)
        System.out.println(heap.remove());        
        heap.printHeap();

    }
}
