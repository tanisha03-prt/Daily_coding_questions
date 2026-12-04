package Priority_Queue;
class MinHeap{
    int[] arr;
    int size;
    int capacity;
    MinHeap(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }
    void insert(int value) {
        if (size == capacity) {
            System.out.println("Heap is full");
            return;
        }
        arr[size] = value;
        int i = size;
        size++;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (arr[i] < arr[parent]) {
                int temp = arr[i];
                arr[i] = arr[parent];
                arr[parent] = temp;
                i = parent;
            } else {
                break;
            }
        }
    }
    int delete() {
        if (size == 0) {
            return -1;
        }
        int deleted = arr[0];
        arr[0] = arr[size - 1];
        size--;
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;
            if (left < size &&
                arr[left] < arr[smallest]) {
                smallest = left;
            }
            if (right < size &&
                arr[right] < arr[smallest]) {
                smallest = right;
            }
            if (smallest == i) {
                break;
            }
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
            i = smallest;
        }
        return deleted;
    }
    int peek() {
        if (size == 0) {
            return -1;
        }
        return arr[0];
    }
    void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
public class minHeap_implementation {
    public static void main(String[] args) {
        MinHeap heap = new MinHeap(10);
        heap.insert(50);
        heap.insert(30);
        heap.insert(40);
        heap.insert(10);
        heap.insert(20);
        System.out.println("Min Heap:");
        heap.display();
        System.out.println("Minimum: " + heap.peek());
        System.out.println("Deleted: " + heap.delete());
        System.out.println("After deletion:");
        heap.display();
    }
    
}


