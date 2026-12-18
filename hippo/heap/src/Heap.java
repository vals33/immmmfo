public class Heap{
    int[] heap;
    
    public void heapSort(int[] heap) {
    int n = heap.length;

    
    for (int i = n / 2 - 1; i >= 0; i--) {
        heapify(heap, n, i);
    }

    
    for (int i = n - 1; i > 0; i--) {
        int temp = heap[0];
        heap[0] = heap[i];
        heap[i] = temp;
        heapify(heap, i, 0);
    }
}

private void heapify(int[] heap, int n, int root) {
    while (true) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < n && heap[left] > heap[largest])
            largest = left;
        if (right < n && heap[right] > heap[largest])
            largest = right;

        if (largest == root) break;

        int temp = heap[root];
        heap[root] = heap[largest];
        heap[largest] = temp;
        root = largest;
    }
}

    
}