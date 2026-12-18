
package citylink;

public class MinHeap {

    private class HeapNode {

        int vertex;
        double distance;

        HeapNode(int vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    private HeapNode[] heap;
    private int size;

    public MinHeap(int capacity) {
        heap = new HeapNode[capacity];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Insert a node
    public void insert(int vertex, double distance) {

        if (size == heap.length) {
            System.out.println("Heap is full!");
            return;
        }

        heap[size] = new HeapNode(vertex, distance);

        int current = size;
        size++;

        while (current > 0) {

            int parent = (current - 1) / 2;

            if (heap[current].distance < heap[parent].distance) {

                HeapNode temp = heap[current];
                heap[current] = heap[parent];
                heap[parent] = temp;

                current = parent;

            } else {
                break;
            }
        }
    }

    // Remove the smallest node
    public int extractMin() {

        if (isEmpty()) {
            return -1;
        }

        int minVertex = heap[0].vertex;

        heap[0] = heap[size - 1];
        size--;

        int current = 0;

        while (true) {

            int left = 2 * current + 1;
            int right = 2 * current + 2;
            int smallest = current;

            if (left < size &&
                    heap[left].distance < heap[smallest].distance) {
                smallest = left;
            }

            if (right < size &&
                    heap[right].distance < heap[smallest].distance) {
                smallest = right;
            }

            if (smallest != current) {

                HeapNode temp = heap[current];
                heap[current] = heap[smallest];
                heap[smallest] = temp;

                current = smallest;

            } else {
                break;
            }
        }

        return minVertex;
    }
}
