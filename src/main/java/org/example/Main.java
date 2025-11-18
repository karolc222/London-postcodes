package org.example;
import org.example.AVLTree.AVLTree;
import org.example.AVLTree.Tree;
import org.example.BenchmarkTool.BenchMarker;
import org.example.BinarySearchTree.BSTree;
import org.example.BinarySearchTree.PostcodeLoader;
import org.example.MinimumHeapTree.MinimumHeap;
import org.example.BinarySearchTree.Benchmark;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.util.Scanner;
import java.util.InputMismatchException;




//my algorithm
// Display a menu with options.
// Read user choice.
// If inserting, prompt for postcode and insert into tree.
// If searching, prompt for postcode and search in tree.
//  If deleting, prompt for postcode and delete from tree.
//  If displaying, print postcodes in in-order traversal.
//  If counting, show the total number of postcodes.
//  If loading from file, read postcodes and insert them.
//  If benchmarking, run timed insert, search, and delete operations.
//  Exit the program if the user chooses to exit.


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Tree tree = null;




        while (true) {
            System.out.println("\n Pick a tree \n" +
                    "1. BST"
                    + "\n2. AVL"
                    + "\n3. Binary Search" );

            System.out.println("\n Tree Operations Menu");
            System.out.println("4. Load postcodes from file");
            System.out.println("5. Insert a postcode");
            System.out.println("6. Search for a postcode");
            System.out.println("7. Delete a postcode");
            System.out.println("8. Display all postcodes (in-order)");
            System.out.println("9. Count total postcodes");
            System.out.println("10. Benchmark using file");
            System.out.println("11. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1 -> {
                        tree = new BSTree();
                    }

                    case 2 -> {
                        tree = new AVLTree();
                    }

                    case 3 -> {
                        tree = new MinimumHeap(20000);
                    }

                    case 4 -> {
                        try {
                            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
                        } catch (Exception e) {
                            // Ignore theme errors
                        }
                        JFileChooser chooser = new JFileChooser();
                        chooser.setDialogTitle("Select a postcode file to load");
                        chooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt"));

                        int result = chooser.showOpenDialog(null);
                        if (result == JFileChooser.APPROVE_OPTION) {
                            String filename = chooser.getSelectedFile().getAbsolutePath();
                            PostcodeLoader.loadFromFile(filename, tree);
                        } else {
                            System.out.println("File loading cancelled.");
                        }
                    }
                    case 5 -> {
                        System.out.print("Enter postcode to insert: ");
                        String postcode = scanner.nextLine();
                        tree.Insert(postcode);
                    }
                    case 6 -> {
                        System.out.print("Enter postcode to search: ");
                        String postcode = scanner.nextLine();
                        boolean found = tree.Search(postcode);
                        System.out.println(found ? "Postcode Found" : "Postcode Not Found");
                    }
                    case 7 -> {
                        System.out.print("Enter postcode to delete: ");
                        String postcode = scanner.nextLine();
                        boolean deleted = tree.Delete(postcode);
                        System.out.println(deleted ? "Postcode Deleted" : "Postcode Not Found");
                    }
                    case 8 -> {
                        String[] postcodes = tree.InOrder();
                        System.out.println("\nPostcodes displayed in order:");
                        for (String pc : postcodes) {
                            System.out.println(pc);
                        }
                    }
                    case 9 -> System.out.println("Total postcodes: " + tree.Count());
                    case 10 -> {
//                        try {
//                            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
//                        } catch (Exception e) {
//                            // Ignore theme errors
//                        }
//                        JFileChooser chooser = new JFileChooser();
//                        chooser.setDialogTitle("Select a postcode file for benchmarking");
//                        chooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt"));
//
//                        int result = chooser.showOpenDialog(null);
//                        if (result == JFileChooser.APPROVE_OPTION) {
//                            String filename = chooser.getSelectedFile().getAbsolutePath();
//                            Benchmark.runBenchmark(filename, 100, 100);
//                        } else {
//                            System.out.println("Benchmarking cancelled.");
//                        }

                        BenchMarker benchmark = new BenchMarker(tree);
                        benchmark.RunTimeNoArgs("count");
                        benchmark.RunTimeNoArgs("inorder");
                        benchmark.RuntimeWithArgs("E14 6FG", "insert");
                        benchmark.RuntimeWithArgs("E14 6FG", "search");
                        benchmark.RuntimeWithArgs("E14 6FG", "delete");
                        benchmark.RuntimeWithArgs("E14 6FG", "insert");
                    }
                    case 11 -> {
                        System.out.println("Exiting...");
                        scanner.close();
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid option. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 8.");
                scanner.nextLine(); // Clear wrong input
            }
        }
    }
}





