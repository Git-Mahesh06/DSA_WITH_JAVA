class MaxHeap1 {
    private final int[] heap;
    private int size;

    public MaxHeap1(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    public void insert(int value) {
        size++;
        heap[size] = value;
        int index = size;
        while (index > 1 && heap[index] > heap[index / 2]) {
            swap(index, index / 2);
            index = index / 2;
        }
    }

    public void generate(int[] arr) {
        for(int item : arr) {
            this.insert(item);
        }
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }



    public void printHeap() {
        for (int i = 1; i <= size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
    public void heapsort(int n){

    }
}

public class maxheap {

    public static void main(String[] args) {
        MaxHeap1 heap = new MaxHeap1(10);
        int[] arr = new int[]{10, 15, 20, 30, 5, 25, 40};
        heap.generate(arr);
        heap.printHeap();
    }
}