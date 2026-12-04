package Priority_Queue;

class MaxHeap {
    int[] arr;
    int size;
    int capacity;
    MaxHeap(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }
    void insert(int value) {
        if (size == capacity) {
            System.out.println("Heap is full");
            return;
        }
        // Step 1: Insert at last position
        arr[size] = value;
        int i = size;
        size++;
        // Step 2: Heapify Up
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (arr[i] > arr[parent]) {
                int temp = arr[i];
                arr[i] = arr[parent];
                arr[parent] = temp;
                i = parent;
            } else {
                break;
            }
        }
    }
    void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
public class insert_in_maxHeap {
    public static void main(String[] args) {
        MaxHeap heap = new MaxHeap(10);
        heap.insert(50);
        heap.insert(30);
        heap.insert(40);
        heap.insert(10);
        heap.insert(20);
        heap.insert(60);
        heap.display();
    }
}
