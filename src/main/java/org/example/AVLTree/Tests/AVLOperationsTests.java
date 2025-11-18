package org.example.AVLTree.Tests;
import org.example.AVLTree.AVLTree;
import org.example.AVLTree.treeNode;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

import org.junit.Assert;
import org.junit.Test;

import javax.swing.tree.TreeNode;


public class AVLOperationsTests {
    AVLTree avlTree = new AVLTree();

    public AVLOperationsTests() throws FileNotFoundException {
        File file = new File("src/main/resources/PostCodeFiles/1000_London_Postcodes.txt");
        Scanner loader = new Scanner(file);

        }
    @Test
    public void DeleteLeafNodeTest() {
        treeNode root = avlTree.root;
        while(root.getLeft() !=null || root.getRight() !=null){
            if(root.getLeft() !=null){
                root = root.getLeft();
                continue;
            }
            else if(root.getRight() !=null) {
                root = root.getRight();
            }
        }
        Assert.assertNull(root.getRight());
        Assert.assertNull(root.getRight());
        avlTree.Delete(root.getVal());
    }
    @Test
    public void Delete1ChildNodeTest(){
        treeNode root = avlTree.root;
        Queue<treeNode> LevelOrderQueue = new LinkedList<treeNode>();

        LevelOrderQueue.add(root);
        while(root.getLeft() !=null && root.getRight() !=null) {
            root = LevelOrderQueue.poll();
            if(root.getLeft() !=null){
                LevelOrderQueue.add(root.getLeft());
            }else {
                Assert.assertNull(root.getLeft());
                avlTree.Delete(root.getVal());
            }
            if(root.getRight() !=null) {
                LevelOrderQueue.add(root.getRight());
            }else{
            Assert.assertNull(root.getRight());
            avlTree.Delete(root.getVal());
            }
        }
    }

    @Test
    public void LL_RotationCase(){
        treeNode current = avlTree.root;
        while (current != null){
            if(avlTree.calculateBalance(current) < -1){
                if(current.getLeft() != null){
                    if(avlTree.calculateBalance(current.getLeft()) < - 1){
                        break;
                    }
                }
            }
            if(current.getLeft() !=null){
                current = current.getLeft();
            }
            else if(current.getRight() !=null){
                current = current.getRight();
            }

        }

        treeNode left = current.getLeft();
        treeNode parent = current.getParent();

        avlTree.RightRotation(current);

        Assert.assertEquals(left.getRight(), current);
        Assert.assertEquals(left.getParent(), parent);
        Assert.assertEquals(current.getParent(), current);

    }

    @Test
    public void LR_RotationCase(){
        treeNode current = avlTree.root;
        while (current != null){
            if(avlTree.calculateBalance(current) < -1){
                if(current.getLeft() != null){
                    if(avlTree.calculateBalance(current.getLeft()) > 1){
                        break;
                    }
                }
            }
            if(current.getLeft() !=null){
                current = current.getLeft();
            }
            else if(current.getRight() !=null){
                current = current.getRight();
            }

        }

        treeNode left = current.getLeft();
        if (left.getRight() != null) {

            treeNode parent = current.getParent();
            treeNode LeftRBranch = current.getLeft().getRight();

            avlTree.LeftRotation(LeftRBranch);
            avlTree.RightRotation(current);

            Assert.assertEquals(LeftRBranch.getLeft(), left);
            Assert.assertEquals(current.getParent(), LeftRBranch);
            Assert.assertEquals(LeftRBranch.getParent(), parent);
            Assert.assertEquals(LeftRBranch.getRight(), current);
            Assert.assertEquals(LeftRBranch.getRight().getParent(), LeftRBranch);
        }

    }
    @Test
    public void RR_RotationCase(){
        treeNode current = avlTree.root;
        while (current != null){
            if(avlTree.calculateBalance(current) > 1){
                if(current.getRight() != null){
                    if(avlTree.calculateBalance(current.getRight()) > 1){
                        break;
                    }
                }
            }
            if(current.getLeft() !=null){
                current = current.getLeft();
            }
            else if(current.getRight() !=null){
                current = current.getRight();
            }

        }

        treeNode right = current.getRight();
        treeNode parent = current.getParent();

        avlTree.RightRotation(current);

        Assert.assertEquals(right.getLeft(), current);
        Assert.assertEquals(right.getParent(), parent);
        Assert.assertEquals(current.getParent(), right);

    }
    @Test
    public void RL_RotationCase(){
        treeNode current = avlTree.root;
        while (current != null){
            if(avlTree.calculateBalance(current) > 1){
                if(current.getLeft() != null){
                    if(avlTree.calculateBalance(current.getLeft()) < 1){
                        break;
                    }
                }
            }
            if(current.getLeft() !=null){
                current = current.getLeft();
            }
            else if(current.getRight() !=null){
                current = current.getRight();
            }

        }

        treeNode right = current.getRight();
        if (right.getLeft() != null) {

            treeNode parent = current.getParent();
            treeNode RightLBranch = current.getRight().getLeft();

            avlTree.RightRotation(RightLBranch);
            avlTree.LeftRotation(current);

            Assert.assertEquals(RightLBranch.getRight(), right);
            Assert.assertEquals(current.getParent(), RightLBranch);
            Assert.assertEquals(RightLBranch.getParent(), parent);
            Assert.assertEquals(RightLBranch.getLeft(), current);
            Assert.assertEquals(RightLBranch.getLeft().getParent(), RightLBranch);
        }

    }

}





