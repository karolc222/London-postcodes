package org.example.BinarySearchTree;
import org.example.AVLTree.Tree;



import java.util.ArrayList;
import java.util.List;

//  Steps:
//    If the tree is empty, create a new code with the postcode and set it as root.
//    If the new postcode is alphabetically less than the current node-Go left and repeat the process
//    If the new postcode is alphabetically greater than the current node-Go right and repeat the process.
//    If the postcode already exists(equal), do nothing-Ignore duplicates
//    Then increase the count by 1 when a new postcode is added.

public class BSTree extends Tree {
    private int count;

    public BSTree() {
        this.root = null;
        this.count = 0;
    }

    @Override
    public void Insert(String nodeValue) {
        if (!Search(nodeValue)) {
            // root is a treeNode; cast when recursing
            root = insertRec((BSTNode) root, nodeValue);
            count++;
        } else {
            System.out.println(nodeValue + " already exists. No insertion made.");
        }
    }

    private BSTNode insertRec(BSTNode node, String nodeValue) {
        if (node == null) {
            return new BSTNode(nodeValue);
        }
        int cmp = nodeValue.compareTo(node.getVal());
        if (cmp < 0) {
            node.setLeft(insertRec((BSTNode) node.getLeft(), nodeValue));
        } else if (cmp > 0) {
            node.setRight(insertRec((BSTNode) node.getRight(), nodeValue));
        }
        // duplicate: nothing
        return node;
    }

    @Override
    public boolean Search(String nodeValue) {
        return searchRec((BSTNode) root, nodeValue);
    }

    private boolean searchRec(BSTNode node, String nodeValue) {
        if (node == null) return false;
        if (nodeValue.equals(node.getVal())) return true;
        if (nodeValue.compareTo(node.getVal()) < 0) {
            return searchRec((BSTNode) node.getLeft(), nodeValue);
        } else {
            return searchRec((BSTNode) node.getRight(), nodeValue);
        }
    }

    @Override
    public boolean Delete(String nodeValue) {
        int before = count;
        root = deleteRec((BSTNode) root, nodeValue);
        return count < before;
    }
    private BSTNode deleteRec(BSTNode node, String nodeValue) {
        if (node == null) return null;

        int cmp = nodeValue.compareTo(node.getVal());
        if (cmp < 0) {
            node.setLeft(deleteRec((BSTNode) node.getLeft(), nodeValue));
        } else if (cmp > 0) {
            node.setRight(deleteRec((BSTNode) node.getRight(), nodeValue));
        } else {
            count--;

            // Node with only one child or no child
            if (node.getLeft() == null)
                return (BSTNode) node.getRight();
            else if (node.getRight() == null)
                return (BSTNode) node.getLeft();

            // Node with two children: get the inorder successor (smallest in the right subtree)
            BSTNode successor = findMin((BSTNode) node.getRight());
            node.setVal(successor.getVal());

            // Delete the inorder successor
            node.setRight(deleteRec((BSTNode) node.getRight(), successor.getVal()));
        }
        return node;
    }


    private BSTNode findMin(BSTNode node) {
        while (node.getLeft() != null) {
            node = (BSTNode) node.getLeft();
        }
        return node;
    }

    @Override
    public String[] InOrder() {
        List<String> result = new ArrayList<>();
        inOrderRec((BSTNode) root, result);
        return result.toArray(new String[0]);
    }

    private void inOrderRec(BSTNode node, List<String> result) {
        if (node == null) return;
        inOrderRec((BSTNode) node.getLeft(), result);
        result.add(node.getVal());
        inOrderRec((BSTNode) node.getRight(), result);
    }

    @Override
    public int Count() {
        return count;
    }


}

