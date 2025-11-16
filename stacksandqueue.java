import java.util.*;

public class stacksandqueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;
    int ptr = -1;

    // Constructor with specified size
    public stacksandqueue(int size) {
        this.data = new int[size];
    }

    // Default constructor
    public stacksandqueue() {
        this(DEFAULT_SIZE);
    }

    // Push item onto the stack
    public boolean push(int item) {
        if (isfull()) {
            System.out.println("Stack is full");
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }

    // Pop item from the stack
    public int pop() throws Exception {
        if (isEmpty()) {
            throw new Exception("Can't pop from an empty stack");
        }
        return data[ptr--];
    }

    // Peek at the top item of the stack
    public int peek() throws Exception {
        if (isEmpty()) {
            throw new Exception("Cannot peek from an empty stack");
        }
        return data[ptr];
    }

    // Check if the stack is full
    public boolean isfull() {
        return ptr == data.length - 1;
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return ptr == -1;
    }

    // Method to find the next greater element to right
    public int[] nextGreaterElement(int[] arr) {
        int[] ans = new int[arr.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                ans[i] = -1;
            } else {
                ans[i] = stack.peek();
            }
            stack.push(arr[i]);
        }
        return ans;
    }
    public int[] nextGreaterElementleft(int[] arr){
        int n=arr.length;
        int[] ans=new int[n];
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<n;i++){
          while(!stack.isEmpty() && stack.peek()<=arr[i]){
             stack.pop();
          }
          if(stack.isEmpty()){
            ans[i]=-1;
          }
          else{
            ans[i]=stack.peek();
          }
          stack.push(arr[i]);
        }
        return ans;
    }
    public int[] nearestsmallertoleft( int[] nums) {
        int n=nums.length;
        Stack<Integer> stack = new Stack<>();
        int[] ans = new int[n];
    
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && stack.peek() >= nums[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                ans[i] = -1;
            } else {
                ans[i] = stack.peek();
            }
            stack.push(nums[i]);
        }
        
        return ans;
    }
    public int[] nearestsmallertoright(int[] arr){
        int n=arr.length;
        int[] ans=new int[n];
        Stack<Integer> stack=new Stack<>();

        for(int i=n-1;i>=0;i--){
         while(!stack.isEmpty() && stack.peek()<= arr[i]){
            stack.pop();
         }
         if(stack.isEmpty()){
            ans[i]=-1;
         }
         else{
            ans[i]=stack.peek();
         }
         stack.push(arr[i]);
        }
        return ans;

    }
   public int[] nextGreaterElements(int[] arr) {  /* for circular arrays */
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> stack = new Stack<>();
        
        // Initialize the answer array with -1, as the default value when no greater element is found.
        for (int i = 0; i < n; i++) {
            ans[i] = -1;
        }

        // Loop through twice the length of the array to simulate circular nature
        for (int i = 2 * n - 1; i >= 0; i--) {
            // Index modulo n simulates wrapping around the array
            int circularIndex = i % n;
            
            // Maintain stack: remove elements that are not greater than the current one
            while (!stack.isEmpty() && stack.peek() <= arr[circularIndex]) {
                stack.pop();
            }
            
            // Only update ans during the first pass (i.e., when i < n)
            if (i < n) {
                if (!stack.isEmpty()) {
                    ans[circularIndex] = stack.peek();
                }
            }
            
            // Push current element index onto the stack
            stack.push(arr[circularIndex]);
        }

        return ans;
    }

    public static void main(String[] args) throws Exception {
        int[] arr = {5,4,3,2,1};
        stacksandqueue s = new stacksandqueue();
        int[] ans = s.nextGreaterElement(arr);
        int[] ans2=s.nextGreaterElementleft(arr);
        int[] ans3=s.nearestsmallertoleft(arr);
       // System.out.println(Arrays.toString(ans3)); // Print the result as a readable array format
    }
}
