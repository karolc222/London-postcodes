package org.example.MinimumHeapTree;

import org.example.AVLTree.Tree;
import org.example.AVLTree.treeNode;

public class MinimumHeap extends Tree {
    private int capacity;
    private int size;
    private String[] heap;

    public MinimumHeap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new String[capacity];
        this.root = null; // required by Tree superclass, but not used in array-based heap
    }
    //getParent, returns index of the parent at a given index of the array
    private int getParent(int index) {
        return (index - 1) / 2;
    }

    //returns index left child
    private int getLeftChild(int index) {
        return 2 * index + 1;
    }

    private int getRightChild(int index) {
        return 2 * index + 2;
    }

    private void swap(int indexOne, int indexTwo) {
        String temp = heap[indexOne];
        heap[indexOne] = heap[indexTwo];
        heap[indexTwo] = temp;
    }

    private void expandCapacity() {
        int newCapacity = capacity * 2;
        String[] newHeap = new String[newCapacity];
        System.arraycopy(heap, 0, newHeap, 0, size);
        heap = newHeap;
        capacity = newCapacity;
    }

    @Override
    public void Insert(String postcode) {
        if (size == capacity) {
            expandCapacity();
        }

        heap[size] = postcode;
        int currentIndex = size;
        size++;

        while (currentIndex > 0 && heap[currentIndex].compareTo(heap[getParent(currentIndex)]) < 0) {
            swap(currentIndex, getParent(currentIndex));
            currentIndex = getParent(currentIndex);
        }
    }

    private void heapifyDown(int index) {
        int smallest = index;
        int left = getLeftChild(index);
        int right = getRightChild(index);

        if (left < size && heap[left].compareTo(heap[smallest]) < 0) {
            smallest = left;
        }

        if (right < size && heap[right].compareTo(heap[smallest]) < 0) {
            smallest = right;
        }

        if (smallest != index) {
            swap(index, smallest);
            heapifyDown(smallest);
        }
    }

    @Override
    public boolean Delete(String postcode) {
        int index = Search(postcode) ? getIndex(postcode) : -1;
        if (index == -1) return false;

        heap[index] = heap[size - 1];
        size--;
        heapifyDown(index);
        return true;
    }

    private int getIndex(String postcode) {
        for (int i = 0; i < size; i++) {
            if (heap[i].equals(postcode)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public boolean Search(String postcode) {
        for (int i = 0; i < size; i++) {
            if (heap[i].equals(postcode)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int Count() {
        return size;
    }

    @Override
    public String[] InOrder() {
        MinimumHeap tempHeap = new MinimumHeap(size);
        for (int i = 0; i < size; i++) {
            tempHeap.Insert(heap[i]);
        }

        String[] sorted = new String[size];
        int i = 0;
        while (tempHeap.size > 0) {
            sorted[i++] = tempHeap.extractMinimum();
        }

        return sorted;
    }

    public String extractMinimum() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }

        String min = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapifyDown(0);
        return min;
    }

}