public class Avl {
    private AvlNode root;
    public Avl() {
        root = null;
    }
    public AvlNode getRoot() {
        return root;
    }
    public void setRoot(AvlNode root) {
        this.root = root;
    }
    public AvlNode rightRotate(AvlNode x) {
        AvlNode y = x.left;
        AvlNode b = y.right;

        y.right = x;
        x.left = b;

        if (b != null) b.parent = x;

        y.parent = x.parent;
        x.parent = y;

        if (y.parent != null) {
            if (y.parent.left == x) y.parent.left = y;
            else y.parent.right = y;
        }
        x.updateHeight();
        x.BF();
        y.updateHeight();
        y.BF();
        return y;
    }

    public AvlNode leftRotate(AvlNode x) {
        AvlNode y = x.right;
        AvlNode b = y.left;

        y.left = x;
        x.right = b;

        if (b != null) b.parent = x;

        y.parent = x.parent;
        x.parent = y;

        if (y.parent != null) {
            if (y.parent.left == x) y.parent.left = y;
            else y.parent.right = y;
        }
        x.updateHeight();
        x.BF();
        y.updateHeight();
        y.BF();

        return y;
    }

    public void insert(int data) {
        AvlNode curr = root;
        if(curr == null) {
            AvlNode root = new AvlNode(data , null);
            this.setRoot(root);
            return;
        }
        while (curr != null) {
            if(curr.data >= data) {
                if(curr.left == null) {
                    curr.left = new AvlNode(data, curr);
                    curr = curr.left;
                    break;
                }
                else
                    curr = curr.left;

            }
            else {
                if(curr.right == null) {
                    curr.right = new AvlNode(data, curr);
                    curr = curr.right;
                    break;
                }
                else
                    curr = curr.right;
            }

        }



        while(curr != null) {
            curr.updateHeight();
            int BF = curr.BF();

            if(BF == 2){
                if(curr.right.bf >= 0){
                    curr = leftRotate(curr);
                } else {
                    rightRotate(curr.right);
                    curr = leftRotate(curr);
                }
            } else if(BF == -2){
                if(curr.left.bf <= 0){
                    curr = rightRotate(curr);
                } else {
                    leftRotate(curr.left);
                    curr = rightRotate(curr);
                }
            }

            if(curr.parent == null) setRoot(curr);

            curr = curr.parent;
        }




    }

    public AvlNode search(int data) {
        AvlNode curr = root;
        while (curr != null) {
            if(curr.data == data) {
                return curr;
            }
            else if(curr.data > data) {
                curr = curr.left;
            }
            else {
                curr = curr.right;
            }
        }
        return null;
    }


    private AvlNode getSuccessor(AvlNode node) {
        AvlNode curr = node.right;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr;
    }

    private void rebalance(AvlNode curr) {
        while (curr != null) {

            curr.updateHeight();
            int bf = curr.BF();

            // Right heavy
            if (bf == 2) {
                if (curr.right.BF() >= 0) {
                    curr = leftRotate(curr);
                } else {
                    rightRotate(curr.right);
                    curr = leftRotate(curr);
                }
            }

            // Left heavy
            else if (bf == -2) {
                if (curr.left.BF() <= 0) {
                    curr = rightRotate(curr);
                } else {
                    leftRotate(curr.left);
                    curr = rightRotate(curr);
                }
            }

            if (curr.parent == null)
                root = curr;

            curr = curr.parent;
        }
    }


    public void delete(AvlNode curr) {
        if (curr == null) return;

        AvlNode startNode = null;

        if (curr.left == null && curr.right == null) {

            startNode = curr.parent;

            if (curr == root) {
                root = null;
            } else {
                if (curr.parent.left == curr)
                    curr.parent.left = null;
                else
                    curr.parent.right = null;
            }
        }

        else if (curr.left == null || curr.right == null) {

            AvlNode child =
                    (curr.left != null) ? curr.left : curr.right;

            startNode = (curr == root) ? child : curr.parent;

            if (curr == root) {
                root = child;
                child.parent = null;
            } else {
                if (curr.parent.left == curr)
                    curr.parent.left = child;
                else
                    curr.parent.right = child;

                child.parent = curr.parent;
            }
        }

        else {
            AvlNode successor = getSuccessor(curr);
            curr.data = successor.data;
            delete(successor);
            return;
        }
        rebalance(startNode);

    }

    public void printInOrder(AvlNode node) {
        if (node == null) return;

        printInOrder(node.left);

        System.out.println(
                "Node: " + node.data +
                        " | Height: " + node.height +
                        " | BF: " + node.bf
        );

        printInOrder(node.right);
    }

}
