package org.example.MinimumHeapTree;
import org.example.MinimumHeapTree.MinimumHeap;

import org.example.AVLTree.Tree;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MinimumHeapTest {
    //creating new heap
    @Test
    void emptyMinimumHeapCount0 () {
        Tree minHeap = new MinimumHeap(5);
        assertEquals (0, minHeap.Count());
    }

    //check the count
    @Test
    void insertPostcodeMinimumHeapCount1 () {
        Tree minHeap = new MinimumHeap(5);
        minHeap.Insert("NW11 HAA");
        assertEquals (1, minHeap.Count());
        assertTrue(minHeap.Search("NW11 HAA"));
    }

   //confirms that the heap starts empty
    @Test
    void insertMultiplePostcodesInOrder () {
        Tree minHeap = new MinimumHeap(5);
        minHeap.Insert("NW11 HAA");
        minHeap.Insert("NW10 VAA");
        minHeap.Insert("WE10 VAA");
        minHeap.Insert("NE10 VAA");
        assertArrayEquals(new String[] {"NE10 VAA","NW10 VAA","NW11 HAA","WE10 VAA"}, minHeap.InOrder());
    }

    //confirms that the smallest postcode is removed and the heap organises itself in the right order
    @Test
    void extractMinimumFromHeap () {
        Tree minHeap = new MinimumHeap(5);
        minHeap.Insert("NW11 HAA");
        minHeap.Insert("NW10 VAA");
        minHeap.Insert("WE10 VAA");
        minHeap.Insert("NE10 VAA");
        assertEquals("NE10 VAA", ((MinimumHeap) minHeap).extractMinimum());
        assertArrayEquals(new String[] {"NW10 VAA","NW11 HAA","WE10 VAA"}, minHeap.InOrder());
    }


}
