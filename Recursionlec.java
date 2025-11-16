import java.util.*;

public class Recursionlec {

    static void print(int n) {
        if (n > 10)
            return; // Base case to stop recursion
        System.out.println(n + 1);
        print(n + 1);
    }

    static int fibo(int n) {
        if (n < 2) {
            return n;
        }
        return fibo(n - 1) + fibo(n - 2);
    }

    static int bsearch(int arr[], int target, int s, int e) {
        if (s > e) {
            return -1; // target not found
        }
        int m = s + (e - s) / 2; // Correct middle index calculation
        if (arr[m] == target) {
            return m; // Target found at index m
        }
        if (target < arr[m]) {
            return bsearch(arr, target, s, m - 1); // Search left half
        }
        return bsearch(arr, target, m + 1, e); // Search right half
    }

    static void printn(int n) {
        if (n == 0) {
            return;
        }
        printn(n - 1);
        System.out.println(n);
    }

    static int fact(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * fact(n - 1);
    }

    static int sumofdigit(int n) {
        if (n == 0) {
            return 0;
        }
        return sumofdigit(n / 10) + (n % 10);
    }

    static int prod(int n) {
        if (n % 10 == n) {
            return n;
        }
        return (n % 10) * prod(n / 10);
    }

    static boolean sortedarr(int[] arr, int index) {
        if (index == arr.length - 1) {
            return true;
        }
        return arr[index] < arr[index + 1] && sortedarr(arr, index + 1);
    }

    static boolean findelement(int[] arr, int target, int index) {
        if (index == arr.length) {
            return false;
        }
        return arr[index] == target || findelement(arr, target, index + 1);
    }

    static int findindex(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        } else {
            return findindex(arr, target, index + 1);
        }
    }

    static int findindexlast(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        int result = findindexlast(arr, target, index + 1); // Search right first
        if (result == -1 && arr[index] == target) {
            return index; // If last occurrence is found, return index
        }
        return result; // Return previous result
    }

    static void findallindex(int[] arr, int target, int index, ArrayList<Integer> list) {
        if (index == arr.length) {
            return;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        findallindex(arr, target, index + 1, list);
    }

    /* Sort list recursively */
    static void Sort(ArrayList<Integer> list) {
        int n = list.size();
        if (n <= 1) {
            return;
        }
        int val = list.remove(n - 1);
        Sort(list);
        insert(list, val);

    }

    static void insert(ArrayList<Integer> list, int val) {
        int n = list.size();
        if (list.size() == 0 || list.get(n - 1) <= val) {
            list.add(val);
            return;
        }
        int temp = list.remove(n - 1);
        insert(list, val);
        list.add(temp);
    }
    /*           */

    /* Sorting the stack recursively in place */
    public void sortstack(Stack<Integer> st) {
        if (!st.isEmpty()) {
            int temp = st.pop();
            sortstack(st);
            insertinsortedstack(st, temp);
        }

    }

    public void insertinsortedstack(Stack<Integer> st, int temp) {
        if (st.isEmpty() || st.peek() <= temp) {
            st.push(temp);
            return;
        }
        int top = st.pop();
        insertinsortedstack(st, temp);
        st.push(top);

    }
    /*     */

    /* Delete kth element of stack , k=size/2+1 */

    public void Deletemiddle(Stack<Integer> st, int size) {
        if (size == 0) {
            return;

        }
        int k = size / 2 + 1;
        solve(st, k);

    }

    public void solve(Stack<Integer> st, int k) {
        if (k == 1) {
            st.pop();
            return;
        }
        int temp = st.pop();

        solve(st, k - 1);
        st.push(temp);

    }

    /* */

    /* Reverse the stack */
    public void reversestack(Stack<Integer> st) {
        if (st.size() == 1) {
            return;
        }
        int val = st.pop();
        reversestack(st);
        swapstack(st, val);

    }

    public void swapstack(Stack<Integer> st, int elem) {
        if (st.size() == 0) {
            st.push(elem);
            return;
        }
        int val = st.pop();
        swapstack(st, elem);
        st.push(val);

    }

    /* */

    /*Towe of Hanoi */

    public void TowerofHanoi(int source,int destination,int helper, int discs){
        if(discs==1){
            System.out.println("Moving disc 1 from " + source + " to " + destination);
            return;
        }
        TowerofHanoi(source, helper, destination, discs - 1);

        System.out.println("Moving disc " + discs + " from " + source + " to " + destination);
        TowerofHanoi(helper, destination, source, discs - 1); 
    }
    /* */
    public static void main(String[] args) {
        Recursionlec obj = new Recursionlec();
        int arr[] = { 2, 4, 5, 6, 7, 8, 9, 9 }; // sorted array
        int target = 9;
        ArrayList<Integer> list = new ArrayList<>();

        findallindex(arr, target, 0, list);
        System.out.println(list); // Output all indices of target
        Stack<Integer> stack = new Stack<>();

        // Push elements onto the stack
        stack.push(8);
        stack.push(3);
        stack.push(3);
        stack.push(6);
        stack.push(1);
        stack.push(2);
        // obj.sortstack(stack);

        // obj.reversestack(stack);
        // while (!stack.isEmpty()) {
            // System.out.print(stack.pop() + "->");
        // }
        // System.out.print("End");
    //  int discs=3;
       obj.TowerofHanoi(1, 2, 3, 3);

    }
}
