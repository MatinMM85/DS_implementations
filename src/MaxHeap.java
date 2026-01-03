import java.util.ArrayList;

public class MaxHeap {
    private DynamicArray dynamicArray;
    public MaxHeap() {
        dynamicArray = new DynamicArray(256);
    }

    private int parent(int i) {
        return i / 2;
    }
    private int left(int i) {
        int idx = 2 * i;
        return  idx;
    }

    private int right(int i) {
        int idx =  2 * i + 1;
        return  idx;
    }



    public void insert(int value) {
        dynamicArray.push(value);
        int idx = dynamicArray.size();
        while(idx > 1) {
            int parent = parent(idx);

            if(parent < 1  || dynamicArray.getValueAt(parent) > dynamicArray.getValueAt(idx)) {
                return;
            }
            dynamicArray.swap(parent, idx);
            idx = parent;
        }

    }

    public int Root(){
        if(dynamicArray.size() == 0){
            System.out.println("Empty!");
            return 0;
        }
        return dynamicArray.getValueAt(1);
    }

    public void deleteRoot(){
        if(dynamicArray.size() == 0){
            System.out.println("Empty!");
            return;
        }
        int last = dynamicArray.size();
        if(last <= 1){
            dynamicArray.pop();
            return;
        }
        dynamicArray.swap(last,1);
        dynamicArray.pop();


        int idx = 1;
        while(idx < dynamicArray.size()){
            int left = left(idx);
            int right = right(idx);
            int maxChild = dynamicArray.maxIndex(left,right);
            if(maxChild == -1  || dynamicArray.maxIndex(maxChild , idx) == idx)
                return;
            dynamicArray.swap(idx,maxChild);
            idx = maxChild;
        }
    }


}
