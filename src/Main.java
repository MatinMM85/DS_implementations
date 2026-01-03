public class Main {
    public static void main(String[] args) {



        //Stack:
        System.out.println("Stack_____________________________");
        Stack stack = new Stack();
        stack.push(1);
        System.out.println(stack.pop());   // 1
        stack.push(2);
        stack.push(3);
        System.out.println(stack.pop());   // 3
        System.out.println(stack.pop());   // 2
        stack.push(4);
        stack.push(5);
        int val = stack.pop();
        int size = stack.getSize();
        System.out.println(size);          // 1
        System.out.println(val);           // 5
        //Queue:
        System.out.println("Queue_____________________________");

        Queue q = new Queue();

/*
مرحله 1: صف خالی است
*/
        System.out.println(q.getSize());
// انتظار: 0

/*
مرحله 2: حذف از صف خالی
*/
        System.out.println(q.Dequeue());
// انتظار: Queue is empty
// انتظار خروجی عددی: -1

/*
مرحله 3: افزودن عناصر
Queue: [10]
*/
        q.Enqueue(10);
        System.out.println(q.getSize());
// انتظار: 1

/*
Queue: [10, 20]
*/
        q.Enqueue(20);
        System.out.println(q.getSize());
// انتظار: 2

/*
Queue: [10, 20, 30]
*/
        q.Enqueue(30);
        System.out.println(q.getSize());
// انتظار: 3

/*
مرحله 4: حذف عناصر
*/
        System.out.println(q.Dequeue());
// انتظار: 10
// Queue: [20, 30]

        System.out.println(q.getSize());
// انتظار: 2

        System.out.println(q.Dequeue());
// انتظار: 20
// Queue: [30]

        System.out.println(q.getSize());
// انتظار: 1

        System.out.println(q.Dequeue());
// انتظار: 30
// Queue: []

        System.out.println(q.getSize());
// انتظار: 0

/*
مرحله 5: حذف دوباره از صف خالی
*/
        System.out.println(q.Dequeue());
// انتظار: Queue is empty
// انتظار خروجی عددی: -1

        System.out.println(q.getSize());
// انتظار: 0


        //MaxHeap:
        System.out.println("MaxHeap_____________________________");
        MaxHeap heap = new MaxHeap();

        heap.insert(10);
        heap.insert(5);
        heap.insert(30);
        heap.insert(20);
        heap.insert(15);

        System.out.println(heap.Root());
// انتظار: 30

        heap.deleteRoot(); // حذف 30
        System.out.println(heap.Root());
// انتظار: 20


        heap.insert(40);
        heap.insert(25);

        System.out.println(heap.Root());
// انتظار: 40


        heap.deleteRoot(); // حذف 40
        System.out.println(heap.Root());
// انتظار: 25


        heap.deleteRoot(); // حذف 25
        System.out.println(heap.Root());
// انتظار: 20


        heap.deleteRoot(); // حذف 20
        System.out.println(heap.Root());
// انتظار: 15


        heap.deleteRoot(); // حذف 15
        System.out.println(heap.Root());
// انتظار: 10


        heap.deleteRoot(); // حذف 10
        System.out.println(heap.Root());
// انتظار: 5


        heap.deleteRoot(); // حذف 5
        System.out.println(heap.Root());
// انتظار: Empty / 0


        //Trie:
        System.out.println("Trie_____________________________");
        Trie trie = new Trie();

        trie.insert("app");
        trie.insert("apple");
        trie.insert("apricot");
        trie.insert("banana");

        System.out.println(trie.search("app"));       // true
        System.out.println(trie.search("apple"));     // true
        System.out.println(trie.search("apricot"));   // true
        System.out.println(trie.search("banana"));    // true
        System.out.println(trie.search("band"));      // false
        System.out.println(trie.search("ap"));        // false

        trie.delete("apple");
        System.out.println(trie.search("apple"));     // false
        System.out.println(trie.search("app"));       // true

        trie.delete("banana");
        System.out.println(trie.search("banana"));    // false

        trie.delete("app");
        System.out.println(trie.search("app"));       // false
        System.out.println(trie.search("apricot"));   // true

        trie.insert("app");
        System.out.println(trie.search("app"));       // true

        trie.insert("application");
        System.out.println(trie.search("application")); // true
        System.out.println(trie.search("app"));         // true

        trie.delete("application");
        System.out.println(trie.search("application")); // false
        System.out.println(trie.search("app"));         // true




        //AVL:
        System.out.println("AVL_____________________________");
        Avl tree = new Avl();

        int[] values = {10, 20, 30, 40, 50, 25};

        System.out.println("=== Inserting values ===");
        for(int valu : values){
            System.out.println("Insert: " + valu);
            tree.insert(valu);
        }

        System.out.println("\n=== In-order traversal with Height & BF ===");
        tree.printInOrder(tree.getRoot());

        System.out.println("\n=== Search Test ===");
        int[] testSearch = {25, 15, 50, 5};
        for(int valu : testSearch){
            AvlNode result = tree.search(valu);
            if(result != null) {
                result.updateHeight();
                result.BF();
                System.out.println("Found: " + valu + " | Height: " + result.height + " | BF: " + result.bf);
            }
            else
                System.out.println("Not Found: " + valu);
        }

        System.out.println("\nRoot Node: " + tree.getRoot().data);

        System.out.println("\n=== Delete Test ===");

        int[] deleteValues = {25, 40, 10, 30};

        for (int vals : deleteValues) {
            System.out.println("Delete: " + vals);
            AvlNode node = tree.search(vals);
            if (node != null) {
                tree.delete(node);
                printInOrder(tree.getRoot());
                System.out.println("Root: " +
                        (tree.getRoot() != null ? tree.getRoot().data : "null"));
                System.out.println("------");
            } else {
                System.out.println("Node not found: " + vals);
            }
        }
        System.out.println("\n=== Extra Insert Test ===");

        int[] extraInsert = {60, 70, 80, 65, 75};

        for (int v : extraInsert) {
            System.out.println("Insert: " + v);
            tree.insert(v);
        }

        System.out.println("\nTree after extra inserts:");
        printInOrder(tree.getRoot());
        System.out.println("Root: " + tree.getRoot().data);

        System.out.println("\n=== Delete Root Test ===");
        System.out.println("Delete Root: " + tree.getRoot().data);
        tree.delete(tree.getRoot());

        System.out.println("\nTree after deleting root:");
        printInOrder(tree.getRoot());
        System.out.println("Root: " + tree.getRoot().data);





    }





    public static void printInOrder(AvlNode node){
        if(node == null) return;

        printInOrder(node.left);
        System.out.println("Node: " + node.data + " | Height: " + node.height + " | BF: " + node.BF());
        printInOrder(node.right);







    }
}