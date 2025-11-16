public class customqueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int end = -1;

    public customqueue(int size) {
        this.data = new int[size];
    }

    public customqueue() {
        this(DEFAULT_SIZE);
    }

    public boolean insert(int item) {
        if (isfull()) {
            return false;
        }
        data[++end] = item;
        return true;
    }

    public int remove() throws Exception {
        if (isempty()) {
            throw new Exception("Queue is empty");
        }
        int removed = data[0];
        for (int i = 1; i <= end; i++) {
            data[i - 1] = data[i];
        }
        end--;
        return removed;
    }

    public int front() throws Exception {
        if (isempty()) {
            throw new Exception("Queue is empty");
        }
        return data[0];
    }

    public void display() {
        for (int i = 0; i <= end; i++) {
            System.out.print(data[i] + "<-");
        }
        System.out.println("END");
    }

    public boolean isfull() {
        return end == data.length - 1;
    }

    public boolean isempty() {
        return end == -1;
    }
    
    
    
    

    public static void main(String[] args) throws Exception {
        customqueue queue = new customqueue();
        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);
        queue.insert(50);
        
        queue.display();

        queue.remove();
        queue.display();
    }
}
