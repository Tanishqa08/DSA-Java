public class binarysearchtree {
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    //insert a node into the BST      O(n) in worst case when the tree is skewed, O(logn) on average for balanced trees
    public static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }
    //search for a node in the BST      O(H) where H is the height of the tree, O(logn) on average for balanced trees, O(n) in worst case when the tree is skewed
    public static boolean search(Node root, int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key) {
            return true;
        }
        if (key < root.data) {
            return search(root.left, key);
        } else {
            return search(root.right, key);
        }
    }
    //inorder traversal of the BST   O(n) where n is the number of nodes in the tree
    public static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
    //delete a node from the BST
    public static Node delete(Node root, int key) {
        // Base case: If the tree is empty or the key is not found 
        if (root == null) {
            return root;
        }
        // Recur down the tree to find the node to be deleted
        if (key < root.data) {
            root.left = delete(root.left, key);
        } else if (key > root.data) {
            root.right = delete(root.right, key);
            //leaf node deletion         O(1)
        } else { 
            if(root.left == null && root.right == null) {
                return null;
            }
            // Node with only one child       O(1)
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // Node with two children: Get the inorder successor (smallest in the right subtree)   O(H) where H is the height of the tree, O(logn) on average for balanced trees, O(n) in worst case when the tree is skewed
            root.data = minValue(root.right);
            // Delete the inorder successor
            root.right = delete(root.right, root.data);
        }
        return root;
    }
    public static int minValue(Node root) {
        int minv = root.data;
        while (root.left != null) {
            minv = root.left.data;
            root = root.left;
        }
        return minv;
    }
    public static void main(String[] args) {
        Node root = null;
        root = insert(root, 50);
        insert(root, 30);
        insert(root, 20);
        insert(root, 40);
        insert(root, 70);
        insert(root, 60);
        insert(root, 80);

        System.out.println("Inorder traversal:");
        inorder(root);

        root = delete(root, 30);
        System.out.println("\nInorder traversal after deletion:");
        inorder(root);

        int keyToSearch = 40;
        if (search(root, keyToSearch)) {
            System.out.println("\n" + keyToSearch + " found in the BST.");
        } else {
            System.out.println("\n" + keyToSearch + " not found in the BST.");
        }
    }
} 




