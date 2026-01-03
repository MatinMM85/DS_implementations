public class Stack {
    private Node top;
    private int size;

    public void push(int value){
        size ++;
        Node temp = new Node(value);
        temp.setNext(top);
        top = temp;

    }

    public int pop(){
        if(top == null){
            System.out.println("Stack is empty");
            return 0;
        }
        size --;
        Node temp = top;
        top = top.getNext();
        return temp.getData();

        }

    public int getSize() {
        return size;
    }


    }



