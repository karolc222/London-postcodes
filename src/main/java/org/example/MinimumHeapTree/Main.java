package org.example.MinimumHeapTree;

import org.example.AVLTree.Tree;
import org.example.BenchmarkTool.BenchMarker;
import org.example.BinarySearchTree.Benchmark;

public class Main {
    /**
     * Main method for testing the MinimumHeap implementation
     */
    public static void main(String[] args) {
        // Create a new minimum heap
        MinimumHeap postcodeHeap = new MinimumHeap(10);

        // Insert some UK postcodes
        postcodeHeap.Insert("SW1A 1AA");  // Buckingham Palace
        postcodeHeap.Insert("EC1A 1BB");  // St. Paul's Cathedral
        postcodeHeap.Insert("W1J 7NT");   // The Ritz London
        postcodeHeap.Insert("NW1 4RY");   // London Zoo
        postcodeHeap.Insert("SE1 7PB");   // The Shard

        // Display the count
        System.out.println("Number of postcodes in heap: " + postcodeHeap.Count());

        // Search for postcodes
        System.out.println("Searching for 'EC1A 1BB': " + postcodeHeap.Search("EC1A 1BB"));
        System.out.println("Searching for 'AB1 2CD': " + postcodeHeap.Search("AB1 2CD"));

        // Extract the minimum postcode
        System.out.println("Minimum postcode: " + postcodeHeap.extractMinimum());
        System.out.println("After extraction, count: " + postcodeHeap.Count());

        // Get all postcodes in order
        MinimumHeap copyHeap = new MinimumHeap(10);
        copyHeap.Insert("SW1A 1AA");
        copyHeap.Insert("EC1A 1BB");
        copyHeap.Insert("W1J 7NT");
        copyHeap.Insert("NW1 4RY");
        copyHeap.Insert("SE1 7PB");

        System.out.println("\nAll postcodes in ascending order:");
        String[] orderedPostcodes = copyHeap.InOrder();
        for (String postcode : orderedPostcodes) {
            System.out.println(postcode);
        }

        // The heap should be empty after InOrder
        System.out.println("\nCount after InOrder: " + copyHeap.Count());
        performBenchmark(postcodeHeap);
    }

    private static void performBenchmark (Tree minHeap) {
        BenchMarker benchmark = new BenchMarker(minHeap);
        benchmark.RunTimeNoArgs("count");
        benchmark.RunTimeNoArgs("inorder");
        benchmark.RuntimeWithArgs("E14 6FG", "insert");
        benchmark.RuntimeWithArgs("E14 6FG", "search");
        benchmark.RuntimeWithArgs("E14 6FG", "delete");
        benchmark.RuntimeWithArgs("E14 6FG", "insert");

    }
}
