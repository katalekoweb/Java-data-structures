class MyNode {
    int data;
    MyNode left;
    MyNode right;

    public MyNode (int data) {
        this.data = data;
    }
}

public class BinaryTree {
    MyNode root;

    public void insert (int data) {
        insertRec(root, data);
    }

    public MyNode insertRec (MyNode root, int data) {
        if (root == null) root = new MyNode(data);
        else if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    public void inorder () {
        System.out.println("Yeahhhh");
        inOrderRec(root);
    }

    public void inOrderRec (MyNode root) {
        System.out.println(root.data);
        if (root != null) {
            inOrderRec(root.left);
            System.out.println(root.data + " ");
            inOrderRec(root.right);
        }
    }
}
