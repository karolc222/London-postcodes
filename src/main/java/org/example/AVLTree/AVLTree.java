package org.example.AVLTree;

import java.util.*;

public class AVLTree extends Tree{
    public treeNode root;

    public AVLTree() {
    }

    public boolean IsBalanced(treeNode node) {
        if (node == null) return true;

        int balance = GetHeight(node.getRight()) - GetHeight(node.getLeft());
        if (Math.abs(balance) >= 2) return false;

        return IsBalanced(node.getLeft()) && IsBalanced(node.getRight());
    }

    @Override
    public int Count() {
        return InOrder().length;
    }

    @Override
    public String[] InOrder() {
        List<String> SortedElements = new ArrayList<>();
        List<treeNode> SortingStack = new ArrayList<>();
        treeNode Root = this.root;
        SortingStack.addFirst(Root);

        while (!SortingStack.isEmpty()) {
            while(SortingStack.getFirst().getLeft() != null) {
                treeNode LeftNode = SortingStack.getFirst().getLeft();
                SortingStack.getFirst().setLeft(null);
                SortingStack.addFirst(LeftNode);
            }

            SortedElements.add(SortingStack.getFirst().getVal());

            if(SortingStack.getFirst().getRight() != null) {
                treeNode RightNode = SortingStack.getFirst().getRight();
                SortingStack.removeFirst();
                SortingStack.addFirst(RightNode);
            }else{
                SortingStack.removeFirst();
            }
        }

        String[] Array = new String[SortedElements.size()];
        for (int i = 0; i < SortedElements.size(); i++) {
            Array[i] = SortedElements.get(i);
            //System.out.println(Array[i]);
        }
        return Array;
    }

    public int calculateBalance(treeNode root) {

        if(root == null) return 0;
        return GetHeight(root.getRight()) - GetHeight(root.getLeft());
    }

    public treeNode FindNode(String nodeValue) {
        if (this.root == null) {
            this.root = new treeNode(nodeValue);
            return this.root;
        }

        treeNode Current = this.root;

        while (!Current.getVal().equals(nodeValue)) {
            if (nodeValue.compareTo(Current.getVal()) < 0) {
                if (Current.getLeft() != null) {
                    Current = Current.getLeft();
                }
                else{
                    return Current;
                }
            }
            if (nodeValue.compareTo(Current.getVal()) > 0) {
                if (Current.getRight() != null) {
                    Current = Current.getRight();
                }
                else{
                    return Current;
                }
            }
        }

        return Current;

    }
    @Override
    public void Insert(String nodeValue) {

        treeNode findPosition = this.FindNode(nodeValue);
        treeNode newNode = new treeNode(nodeValue);
        if (findPosition.getVal().equals(nodeValue)) {
            return;
        }
        if(nodeValue.compareTo(findPosition.getVal()) < 0){
            findPosition.setLeft(newNode);
            findPosition.getLeft().setParent(findPosition);
        }
        else{
            findPosition.setRight(newNode);
            findPosition.getRight().setParent(findPosition);
        }
        if (calculateBalance(findPosition.getParent()) > 1 || calculateBalance(findPosition.getParent()) < -1) {
            BalanceTree(findPosition.getParent());
        }
    }

    @Override
    public boolean Search(String nodeValue) {
        if (!this.FindNode(nodeValue).getVal().equals(nodeValue)) {
            return false;
        }
        return true;
    }


    public int GetHeight(treeNode root) {

    int LeftHeight = -1;
    int RightHeight = -1;

    if (root == null){
        return -1;
    }
    if(root.getLeft() != null) {
        LeftHeight = GetHeight(root.getLeft());
    }
    if(root.getRight() != null) {
        RightHeight = GetHeight(root.getRight());
    }

    return Math.max(LeftHeight, RightHeight) + 1;
    }



    @Override
    public boolean Delete(String nodeValue) {

        treeNode findPosition = this.FindNode(nodeValue);

        if (findPosition.getVal().equals(nodeValue)) {
            treeNode parent = findPosition.getParent();
            treeNode rightBranch = findPosition.getRight();
            treeNode leftBranch = findPosition.getLeft();

            if (findPosition.getRight() != null && findPosition.getLeft() != null) {

                while(rightBranch.getLeft() != null){
                        rightBranch = rightBranch.getLeft();
                }
                findPosition.setVal(rightBranch.getVal());
                if (rightBranch.getRight() != null) {
                    rightBranch.getParent().setLeft(rightBranch.getRight());
                    rightBranch.getRight().setParent(rightBranch.getParent());
                } else {
                    rightBranch.getParent().setLeft(null);
                }

                    BalanceTree(findPosition);

            } else if (findPosition.getLeft() != null || findPosition.getRight() != null) {
                if (findPosition.getRight() == null && findPosition.getLeft() != null) {
                    if (parent.getRight() == findPosition) {
                        parent.setRight(leftBranch);
                    }
                    if (parent.getLeft() == findPosition) {
                        parent.setLeft(leftBranch);
                    }

                    BalanceTree(parent);

                }
                if (findPosition.getLeft() == null && findPosition.getRight() != null) {
                    if (parent.getLeft() == findPosition) {
                        parent.setLeft(rightBranch);

                    }
                    if (parent.getRight() == findPosition) {
                        parent.setRight(rightBranch);
                    }

                    BalanceTree(parent);
                }
            } else {
                if (parent.getLeft() == findPosition) {
                    parent.setLeft(null);
                    }
                if (parent.getRight() == findPosition) {
                    parent.setRight(null);
                    }

                }
            return true;
            }
        return false;
    }

    public void RightRotation(treeNode target) {
        treeNode parent;
        treeNode left = target.getLeft();
        treeNode leftRightBranch;

        if(left.getRight() != null){
            leftRightBranch = left.getRight();
            target.setLeft(leftRightBranch);
            leftRightBranch.setParent(target);
        }
        else{
            target.setLeft(null);
        }

        left.setRight(target);

        if(target.getParent() != null){
            parent = target.getParent();
            left.setParent(parent);
            if(parent.getLeft() == target){
                parent.setLeft(left);
            }
            if(parent.getRight() == target){
                parent.setRight(left);
            }
        }else{
            left.setParent(null);
            this.root = left;
        }

        target.setParent(left);


    }

    public void LeftRotation(treeNode target) {

        treeNode parent;
        treeNode right = target.getRight();
        treeNode rightLeftBranch;

        if(right.getLeft() != null){
            rightLeftBranch = right.getLeft();
            target.setRight(rightLeftBranch);
            rightLeftBranch.setParent(target);
        } else{
            target.setRight(null);
        }


        right.setLeft(target);

        if(target.getParent() != null){
            parent = target.getParent();
            right.setParent(parent);
            if(parent.getLeft() == target){
                parent.setLeft(right);
            }
            if(parent.getRight() == target){
                parent.setRight(right);
            }
        }else{
            right.setParent(null);
            this.root = right;
        }

        target.setParent(right);

    }

    void BalanceNode(treeNode root) {
        int balance = calculateBalance(root);

        if (balance < -1) {
            int childBalance = calculateBalance(root.getLeft());
            if (childBalance <= 0) {
                RightRotation(root);
            } else {
                LeftRotation(root.getLeft());
                RightRotation(root);
            }
        } else if (balance > 1) {
            int childBalance = calculateBalance(root.getRight());
            if (childBalance >= 0) {
                LeftRotation(root);
            } else {
                RightRotation(root.getRight());
                LeftRotation(root);
            }
        }
    }


    void BalanceTree(treeNode root) {
        treeNode current = root;

        while (current != null ){
                BalanceNode(current);
                current = current.getParent();

            }

        }
    }

