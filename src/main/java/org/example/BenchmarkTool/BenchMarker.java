package org.example.BenchmarkTool;

import org.example.AVLTree.Tree;

import java.util.List;
import java.util.function.Supplier;
import java.util.function.Consumer;

public class BenchMarker {


    private Tree tree;

    private Supplier<Integer> Count;
    private Supplier<Boolean> Delete;
    private Supplier<Boolean> Search;
    private Consumer<String> Insert;
    private Supplier<String[]> inOrder;


    public BenchMarker(Tree Tree) {
        this.tree = Tree;
    }

    public void setTree(Tree Tree) {
        this.tree = Tree;
    }


    private void InitFuncsWithArgs(String InsertDeleteArg, String operation) {

        Consumer<String> Insert = (_) -> this.tree.Insert(InsertDeleteArg);
        Supplier<Boolean> Delete = () -> this.tree.Delete(InsertDeleteArg);
        Supplier<Boolean> Search = () -> this.tree.Search(InsertDeleteArg);


        switch (operation) {
            case "insert":
                this.Insert = Insert;
                break;
            case "delete":
                this.Delete = Delete;
                break;
            case "search":
                this.Search = Search;
                break;

        }
    }

    private void InitFuncsNoArgs(String operation) {
        Supplier<String[]> inOrder = () -> this.tree.InOrder();
        Supplier<Integer> Count = () -> this.tree.Count();
        switch (operation) {
            case "inorder":
                this.inOrder = inOrder;
                break;
            case "count":
                this.Count = Count;
                break;
        }

    }

    public void RuntimeWithArgs(String arg, String operation) {

        long runtime;

        if (operation.equals("delete")) {
            InitFuncsWithArgs(arg, "delete");
            System.out.println("Tree size before ->" + tree.Count());
            long start = System.nanoTime();
            this.Delete.get();
            long end = System.nanoTime();
            runtime = (end - start) / 1000000;
            System.out.println(runtime +"ms");
        }
        if (operation.equals("search")) {
            InitFuncsWithArgs(arg, "search");
            long start = System.nanoTime();
            this.Search.get();
            long end = System.nanoTime();
            runtime = (end - start) / 1000000;
            System.out.println(runtime +"ms");
        }
        if (operation.equals("insert")) {
            InitFuncsWithArgs(arg, "insert");
            long start = System.nanoTime();
            this.Insert.accept(arg);
            long end = System.nanoTime();
            runtime = (end - start) / 100000;
            System.out.println(runtime +"ms");
        }


    }

    public void RunTimeNoArgs(String operation) {
        long runtime;
        if (operation.equals("count")) {
            InitFuncsNoArgs(operation);
            long start = System.nanoTime();
            this.Count.get();
            long end = System.nanoTime();
            runtime = (end - start) / 1000000;
            System.out.println(runtime +"ms");
        }
        if (operation.equals("inorder")) {
            InitFuncsNoArgs(operation);
            long start = System.nanoTime();
            this.inOrder.get();
            long end = System.nanoTime();
            runtime = (end - start) / 1000000;
            System.out.println(runtime +"ms");
        }

    }

    public void TreeConstructionRuntime(List<String> values) {

        long runtime;

        long start = System.nanoTime();
        for (int i = 1; i < values.size(); i++) {
            InitFuncsWithArgs(values.get(i), "insert");
            this.Insert.accept(values.get(i));
        }
        long end = System.nanoTime();
        runtime = (end - start) / 1000000;
        System.out.println(runtime +"ms");

    }
}

