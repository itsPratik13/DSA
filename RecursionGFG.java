import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class RecursionGFG {

    /* 50 Problems of recursion on GFG */
    static void print(int n) {
        if (n < 1) {
            return;
        }
        System.out.println(n);
        print(n - 1);
    }

    static void printreverse(int n) {
        if (n < 1) {
            return;
        }

        printreverse(n - 1);
        System.out.println(n);
    }

    static double mean(int[] arr) {
        int sum = findsum(arr, 0);
        return (double) sum / arr.length;
    }

    static int findsum(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + findsum(arr, index + 1);
    }

    static int sumofnaturalnums(int n) {
        if (n < 1) {
            return 0;
        }
        return n + sumofnaturalnums(n - 1);
    }

    static String decimaltobinary(int n) {
        if (n == 0) {
            return "";
        }
        return decimaltobinary(n / 2) + n % 2;
    }

    static String reversestr(String s, int index) {

        if (index < 0) {
            return "";
        }

        return s.charAt(index) + reversestr(s, index - 1);

    }

    static int strlen(String s) {
        if (s.equals("")) {
            return 0;

        }
        return 1 + strlen(s.substring(1));
    }

    static int sumofdigits(int n) {
        if (n / 10 == 0) {
            return n;

        }
        return n % 10 + sumofdigits(n / 10);
    }

    static int maxofarray(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }
        int maxelem = maxofarray(arr, index + 1);
        return Math.max(arr[index], maxelem);
    }

    static int minofarray(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }
        int minelem = minofarray(arr, index + 1);
        return Math.min(arr[index], minelem);
    }

    static boolean palindrome(String s, int left) {
        int right = s.length() - 1 - left;
        if (left >= right) { // middle element or
            return true;
        }
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }
        return palindrome(s, left + 1);

    }

    /* remove adjacent duplicates */
    static void removeDuplicates(StringBuilder input, int length) {
        // Pointer to build the result string
        int resultIndex = 0;

        // Loop through the input string
        for (int current = 0; current < length; current++) {
            // If current character is the same as the next one
            if (current < length - 1 && input.charAt(current) == input.charAt(current + 1)) {
                // Skip all adjacent duplicates
                while (current < length - 1 && input.charAt(current) == input.charAt(current + 1)) {
                    current++;
                }
            } else {
                // If not a duplicate, keep the character
                input.setCharAt(resultIndex++, input.charAt(current));
            }
        }

        // Trim the string to the new length after removing duplicates
        input.setLength(resultIndex);

        // If we removed something, repeat the process recursively
        if (resultIndex != length) {
            removeDuplicates(input, resultIndex);
        }
    }

    // Public function to initiate the duplicate removal
    static String removeAllAdjacentDuplicates(String str) {
        StringBuilder input = new StringBuilder(str);

        // Start the recursive removal process
        removeDuplicates(input, input.length());

        // Return the final result
        return input.toString();
    }

    /* */

    /*product of 2 numbers using recursion */
    public int multiply(int a,int b){
        if(b==0){
            return 0;
        }
        return a+multiply(a, b-1);
    }
    /* */

    /*string to integer */
    public int StrtoInt(String s){
        if(s.length()==1){
            return s.charAt(0)-'0';
        }
        int smallinput=StrtoInt(s.substring(0, s.length()-1));
        int lastdigit=s.charAt(s.length()-1) -'0';
        return smallinput*10+lastdigit;
    }
    /* */
    /* Print the subsequences */
    public void subsequence(String ip,String op,ArrayList<String> list){
        if(ip.length()==0){
            list.add(op);
            return;
        }
        subsequence(ip.substring(1), op+ip.charAt(0), list); //take character
        subsequence(ip.substring(1), op, list); //don't take character
        


    }
    /* */
    /*Unique Subsets */
    public void uniquesubsequence(String ip,String op,HashSet<String> set){
        if(ip.length()==0){
           set.add(op);
            return;
        }
        uniquesubsequence(ip.substring(1), op+ip.charAt(0),set);
        uniquesubsequence(ip.substring(1), op,set);
        
    }
    /* */
    /*remove repeating letters */
    public String remove(String ip,char ch){
        if(ip.length()==0){
            return "";
        }
        char c=ip.charAt(0);
        if(ch==c){
            return remove(ip.substring(1),ch); //skip the letter
        }
        else{
            return c+remove(ip.substring(1), ch); //take the letter
        }
    }
    /* */
    /*space permutation  str=abc-> a-b-c.a-bc,ab-c */
    public void firstchar(String s){
       
         String ans=""+s.charAt(0);
         spacepermutations(s.substring(1),ans);
        
    }
    public void spacepermutations(String s,String ans){
        if(s.length()==0){
           System.out.println(ans);
           return;
        }
        spacepermutations(s.substring(1), ans+"-"+s.charAt(0));  //take
        spacepermutations(s.substring(1), ans+s.charAt(0)); //dont take dash
    }
    /* */
    /*Capitalize the string with permutations  str=ab  -> ab,Ab,Ba,AB */
    public void Capitalizestr(String ip,String op){
        if(ip.length()==0){
             System.out.println(op);
            return;
        }
        Capitalizestr(ip.substring(1), op+Character.toUpperCase(ip.charAt(0)));
        Capitalizestr(ip.substring(1), op+ip.charAt(0));
    }
    /* */
    /*Generate balanced paranthesis */
    public void generate(int n){
        int open=n,close=n;
        List<String> list=new ArrayList<>();
        String op="";
        solveparanthesis(open, close, op, list);
        for (String s : list) {
            System.out.println(s);
        }
       

    }
    public void solveparanthesis(int open,int close,String op,List<String> list){
        if(open==0 && close==0){
            list.add(op);
            return;
        }
        if(open>0){
        solveparanthesis(open-1, close, op+'(', list);

        }
        if(open<close){
            solveparanthesis(open, close-1, op+')', list);
        }
       
    }
    /**/
    /*generate binary of length  where no of 1s are greater than or equal to number of 0s */
    public void generatebinary(int n){
        int ones=0,zeroes=0;
        String op="";
        List<String> list=new ArrayList<>();
        solvebinary(ones,zeroes,op,list,n);
        for (String s : list) {
            System.out.println(s);
        }


    }
    public void solvebinary(int ones,int zeroes,String op,List<String> list,int n){
        if(n==0){
            list.add(op);
            return;
        }
        
        if(ones>zeroes){
             solvebinary(ones, zeroes+1, op+'0', list, n-1);
        }
        solvebinary(ones+1, zeroes, op+'1', list, n-1);
        
    
    }
    /* */
    /*Josephus problem */
      public static int findSurvivor(List<Integer> arr, int k) {
        return josephusRecursive(arr, k, 0);
    }

    private static int josephusRecursive(List<Integer> arr, int k, int cur) {
        if (arr.size() == 1)
            return arr.get(0);

        // Find next person to eliminate
        int indexToRemove = (cur + k - 1) % arr.size();
        arr.remove(indexToRemove);

        // Recur with reduced list and updated current index
        return josephusRecursive(arr, k, indexToRemove % arr.size());
    }
    /* */

    public static void main(String[] args) {
        RecursionGFG obj = new RecursionGFG();
        int arr[] = { 1, 2, 3, 4, 5 };
        int arr1[] = { 7, 9, 3, 1, 8 };
        // System.out.println(obj.mean(arr));
        ArrayList<String> list=new ArrayList<>();
        HashSet<String> set=new HashSet<>();
        String s = "ab";
        int n = 123;
        // System.out.println(obj.multiply(5, 2));
        // obj.subsequence(s, "", list);
        // for(String str:list){
        //   System.out.println(str);
        // }
    //    System.out.println(obj.remove("abbbcbcbadad",  'a'));;
    //    obj.uniquesubsequence("aab", "", set);
    //    for(String str:set){
        // System.out.println(str);
    //   }
     obj.generatebinary(3);
      

       
        // System.out.println(obj.minofarray(arr1, 0));

    }

}
