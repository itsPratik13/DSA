public class customcircularqueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    protected int end = 0, front = 0;
    private int size;

    public customcircularqueue() {
        this(DEFAULT_SIZE);
    }

    public customcircularqueue(int size) {
        this.data = new int[size];
    }

    public boolean insert(int item) {
        if (isfull()) {
            return false;
        }
        data[end] = item;  
        end = (end + 1) % data.length;  
        size++;
        return true;
    }

    public int remove() throws Exception {
        if (isempty()) {
            throw new Exception("Queue is empty");
        }
        int removed = data[front];
        front = (front + 1) % data.length; 
        size--;
        return removed;
    }

    public int front() throws Exception {
        if (isempty()) {
            throw new Exception("Queue is empty");
        }
        return data[front];
    }

    public void display() {
        if (isempty()) {
            System.out.println("Queue is empty");
            return;
        }
        int i = front;
        int count = 0;
        while (count < size) { 
            System.out.print(data[i] + " <- ");
            i = (i + 1) % data.length;  
            count++;
        }
        System.out.println("END");
    }

    public boolean isfull() {
        return size == data.length;
    }

    public boolean isempty() {
        return size == 0;
    }

    public static void main(String[] args) throws Exception {
        customcircularqueue queue = new customcircularqueue();

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);
        queue.insert(50);

        queue.display();
    }
}
