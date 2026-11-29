class Node {
    int key;
    Node left, right;
    int heightLeft, heightRight;

    Node(int key) {
        this.key = key;
        this.left = null;
        this.right = null;
        this.heightLeft = 1;
        this.heightRight = 1;
    }
}

class AVLTree {
    Node root;

    int getBalanceFactor(Node node) {
        return node.heightLeft - node.heightRight;
    }



    Node llRotation(Node node) {
        Node left = node.left;
        Node plr = left.right;
        node.left = plr;
        left.right = node;
        updateHeight(node);
        updateHeight(left);
        return left;
    }
    Node lrRotation(Node node) {
        node.left = rrRotation(node.left);
        return llRotation(node);
    }

    Node rrRotation(Node node) {
        Node right = node.right;
        Node prl = right.left;
        node.right = prl;
        right.left = node;
        updateHeight(node);
        updateHeight(right);
        return right;
    }

    Node rlRotation(Node node) {
        node.right = llRotation(node.right);
        return rrRotation(node);
    }


    private void updateHeight(Node node) {
        if(node == null) {
            return;
        }
        Node left = node.left;
        Node right = node.right;
        if(left == null) {
            node.heightLeft = 1;
        } else {
            node.heightLeft = left.heightLeft > left.heightRight ? left.heightLeft + 1 : left.heightRight + 1;
        }
        if(right == null) {
            node.heightRight = 1;
        } else {
            node.heightRight = right.heightLeft > right.heightRight ? right.heightLeft + 1 : right.heightRight + 1;
        }
    }

    Node insert(Node node, int key) {
        if (node == null) {
            return new Node(key);
        }

        if (key < node.key) {
            node.left = insert(node.left, key);
        } else if (key > node.key) {
            node.right = insert(node.right, key);
        } else {
            return node;
        }
        updateHeight(node);


        if (getBalanceFactor(node) == 2 && getBalanceFactor(node.left) == 1) {
            node = llRotation(node);
        }

        if (getBalanceFactor(node) == 2 && getBalanceFactor(node.left) == -1) {
            node = lrRotation(node);
        }
        if (getBalanceFactor(node) == -2 && getBalanceFactor(node.right) == -1) {
            node = rrRotation(node);
        }
        if (getBalanceFactor(node) == -2 && getBalanceFactor(node.right) == 1) {
            node = rlRotation(node);
        }
        return node;
    }

    void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.key + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }



}

public class CreationofAVL {
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();
        tree.root = tree.insert(tree.root, 10);
        tree.root = tree.insert(tree.root, 20);
        tree.root = tree.insert(tree.root, 30);
        tree.root = tree.insert(tree.root, 40);
        tree.root = tree.insert(tree.root, 50);
        tree.root = tree.insert(tree.root, 25);

        tree.preOrder(tree.root);
    }
}