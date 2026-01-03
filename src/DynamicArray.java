public class DynamicArray {
    private int maxSize;
    private int size;
    private int[] data;

    DynamicArray(int maxSize) {
        if(maxSize < 10) {
            maxSize = 10;
        }
        this.maxSize = maxSize;
        data = new int[maxSize];
        data[0] = maxSize; //initial size
        size = 1; //start from index 1
    }

    public void push(int value) {
        if (size == maxSize) {
            int[] newData = new int[maxSize * 2];
            for (int i = 0; i < maxSize; i++) {
                newData[i] = data[i];
            }
            data = newData;
            maxSize *= 2;
        }
        data[size++] = value;
    }

    public int pop() {
        if (size == 0) {
            System.out.println("Array is empty");
            return -1;
        }
        int val = data[--size];
        if(size <= maxSize/2 && maxSize/2 >= data[0]){
            int[] newData = new int[maxSize/2];
            for (int i = 0; i < size; i++) {
                newData[i] = data[i];
            }
            data = newData;
            maxSize /= 2;
        }
        return val;
    }

    public int size() {
        return size-1;
    }

    int getValueAt(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Index out of bounds");
            return -1;
        }
        return data[index];
    }

    int maxIndex(int idx1 , int idx2) {
        if(idx1 > size-1 && idx2 > size-1) {
            return -1;
        }
        if (idx1 > size-1)
            idx1 = idx2;
        if (idx2 > size-1)
            idx2 = idx1;

        if(data[idx1] > data[idx2]){
            return idx1;
        }
        return idx2;
    }

    void swap(int idx1 , int idx2) {
        int temp = data[idx1];
        data[idx1] = data[idx2];
        data[idx2] = temp;
    }


}
