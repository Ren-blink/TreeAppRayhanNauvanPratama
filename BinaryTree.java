import java.util.LinkedList;
import java.util.Queue;

//MILIK RAYHAN NAUVAN PRATAMA NIM:255150407111029
public class BinaryTree {
    Node root;

    public void add(String data) {
        if (root == null) {
            root = new Node(data);
            return;
        }
        root.add(data);
    }

    public void preTraverse(Node node) {
        if (node == null) return;
        System.out.printf("[%s", node.data);
        preTraverse(node.left);
        preTraverse(node.right);
    }

    public void inTraverse(Node node) {
        if (node == null) return;
        inTraverse(node.left);
        System.out.printf("[%s", node.data);
        inTraverse(node.right);
    }

    public void postTraverse(Node node) {
        if (node == null) return;
        postTraverse(node.left);
        postTraverse(node.right);
        System.out.printf("[%s", node.data);
    }

    // Method Level-order traversal (BFS)
    public void levelTraverse(Node node) {
        if (node == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(node);              // Enqueue root

        while (!queue.isEmpty()) {
            Node current = queue.poll();               // Dequeue
            System.out.printf("[%s]", current.data);  // Proses node

            if (current.left != null)                  // Enqueue anak kiri
                queue.add(current.left);
            if (current.right != null)                 // Enqueue anak kanan
                queue.add(current.right);
        }
    } 

    // Method untuk menghitung jumlah node dalam binary tree
    public int countNodes(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    // Method untuk menghitung jumlah node dari root
    public int countNodes() {
        return countNodes(root);
    }

    //method untuk menghitung jumlah daun dalam BT
    public int countLeaves(Node node) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return 1;
        }
        return countLeaves(node.left) + countLeaves(node.right);
    }

    //method untuk mengeluarkan hasil jumlah daun dari BT
    public int countLeaves() {
        return countLeaves(root);
    }

    //method untuk meghitung tinggi dari BT
    public int countHeight(Node node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = countHeight(node.left);
        int rightHeight = countHeight(node.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    //method untuk mengeluarkan hasil tinggi dari BT    
    public int countHeight() {
        return countHeight(root);
    }

    //adanya PSVM dengan body seperti nomor 2
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        for (int i = 0; i < 10; i++) {
            String nilai = String.valueOf((char) ('A' + (int)(Math.random() * 26)));
            System.out.printf("Nilai %s dimasukkan. \n", nilai);
            tree.add(nilai);
        }

        tree.preTraverse(tree.root);
        tree.inTraverse(tree.root);
        tree.postTraverse(tree.root);

        // Menampilkan hasil level-order traversal
        System.out.print("Level-order : ");
        tree.levelTraverse(tree.root);
        System.out.println();

        // Menampilkan jumlah node dalam binary tree
        int jumlahNode = tree.countNodes(tree.root);
        System.out.printf("Jumlah node dalam binary tree: %d\n", jumlahNode);

        // menampilkan jumlah daun dalam binary tree
        int jumlahDaun = tree.countLeaves(tree.root);
        System.out.printf("Jumlah daun dalam binary tree: %d\n", jumlahDaun);

        // menampilkan tinggi dari binary tree
        int tinggiTree = tree.countHeight(tree.root);
        System.out.printf("Jumlah tinggi dari binary tree: %d\n", tinggiTree);
    }
}