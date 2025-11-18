package org.example.BinarySearchTree;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

public class BSTreeTest {
    private BSTree tree;

    @BeforeEach
    public void setUp() {
        tree = new BSTree();
    }

    @Test
    public void testInsertAndSearch() {
        assertFalse(tree.Search("E14 9QL"), "Empty tree should not find any postcode.");
        tree.Insert("E14 9QL");
        assertTrue(tree.Search("E14 9QL"), "Postcode should be found after insertion.");
        assertFalse(tree.Search("W1A 1AA"), "Postcode should not be found if not inserted.");
    }

    @Test
    public void testInsertDuplicate() {
        tree.Insert("E14 9QL");
        tree.Insert("E14 9QL"); // Duplicate
        assertEquals(1, tree.Count(), "Count should not increase for duplicates.");
    }

    @Test
    public void testDelete() {
        tree.Insert("E14 9QL");
        tree.Insert("W1A 1AA");
        assertTrue(tree.Delete("E14 9QL"), "Postcode should be deleted successfully.");
        assertFalse(tree.Search("E14 9QL"), "Deleted postcode should not be found.");
        assertTrue(tree.Search("W1A 1AA"), "Other postcodes should still exist.");
        assertFalse(tree.Delete("NON_EXISTENT"), "Deleting non-existent postcode should return false.");
    }

    @Test
    public void testInOrderTraversal() {
        tree.Insert("W1A 1AA");
        tree.Insert("E14 9QL");
        tree.Insert("C1A 1AA");
        tree.Insert("B2 5TB"); // Additional postcode
        String[] expectedOrder = {"B2 5TB", "C1A 1AA", "E14 9QL", "W1A 1AA"};
        assertArrayEquals(expectedOrder, tree.InOrder(), "In-order traversal should return sorted postcodes.");
    }

    @Test
    public void testCount() {
        assertEquals(0, tree.Count(), "Initial count should be 0.");
        tree.Insert("E14 9QL");
        assertEquals(1, tree.Count(), "Count should increase after insertion.");
        tree.Insert("W1A 1AA");
        assertEquals(2, tree.Count(), "Count should reflect number of postcodes.");
        tree.Delete("E14 9QL");
        assertEquals(1, tree.Count(), "Count should decrease after deletion.");
    }

    @Test
    public void testLargeDataset() {
        String[] postcodes = {"A1 1AA", "B2 2BB", "C3 3CC", "D4 4DD", "E5 5EE", "F6 6FF"};
        for (String pc : postcodes) {
            tree.Insert(pc);
        }
        assertEquals(postcodes.length, tree.Count(), "Count should match number of insertions.");
        assertTrue(tree.Search("C3 3CC"), "Postcode should be found in large tree.");
        assertArrayEquals(postcodes, tree.InOrder(), "In-order should work for larger trees.");
    }

    @Test
    public void testReverseOrderInsert() {
        // Worst-case for BST (degenerates to a linked list)
        tree.Insert("E5 5EE");
        tree.Insert("D4 4DD");
        tree.Insert("C3 3CC");
        tree.Insert("B2 2BB");
        tree.Insert("A1 1AA");
        String[] expectedOrder = {"A1 1AA", "B2 2BB", "C3 3CC", "D4 4DD", "E5 5EE"};
        assertArrayEquals(expectedOrder, tree.InOrder(), "Reverse-order insert should still sort correctly.");
    }
}