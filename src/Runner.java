public class Runner {
    public static void main(String[] args) {
        /*
        Queue q = new Queue();
        q.enQueue(5);
        q.deQueue();
        q.show();
         */

        BinaryTree binaryTree = new BinaryTree();
        binaryTree.insert(8);
        binaryTree.insert(7);
        binaryTree.insert(12);
        binaryTree.insert(15);
        binaryTree.insert(2);
        binaryTree.insert(5);

        binaryTree.inorder();
    }
}
