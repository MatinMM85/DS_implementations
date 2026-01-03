public class AvlNode {
    int data;
    AvlNode left;
    AvlNode right;
    AvlNode parent;
    int height;
    int bf;

    int BF() {
        int leftHeight = (left == null) ? -1 : left.height;
        int rightHeight = (right == null) ? -1 : right.height;
        bf =  rightHeight - leftHeight;
        return bf;
    }

    void updateHeight(){
        int leftHeight = (left == null) ? -1 : left.height;
        int rightHeight = (right == null) ? -1 : right.height;
        if(leftHeight > rightHeight)
            height = leftHeight+1;
        else
            height = rightHeight+1;
    }

    AvlNode(int data , AvlNode parent) {
        this.data = data;
        this.parent = parent;
        this.height = 0;
        this.bf = 0;
    }


}
