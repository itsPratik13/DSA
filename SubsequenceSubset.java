import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class SubsequenceSubset {

    // Function to find all subsequences of a string (including the empty subsequence)
    static ArrayList<String> getSubsequences(String input, String output) {
        // Base case: If the output string is empty, return the current subsequence
        if (output.isEmpty()) {
            ArrayList<String> subsequences = new ArrayList<>();
            subsequences.add(input);
            return subsequences;
        }

        // Recursive case: Include or exclude the first character of the output string
        char ch = output.charAt(0);
        ArrayList<String> include = getSubsequences(input + ch, output.substring(1));  // Include current character
        ArrayList<String> exclude = getSubsequences(input, output.substring(1));        // Exclude current character

        // Combine the subsequences from both cases
        include.addAll(exclude);
        return include;
    }

    // Function to find all subsequences of a string, returned as lists of characters
    static ArrayList<ArrayList<Character>> getSubsequencesAsList(String input, String output) {
        // Base case: If the output string is empty, return the current subsequence as a list of characters
        if (output.isEmpty()) {
            ArrayList<ArrayList<Character>> result = new ArrayList<>();
            ArrayList<Character> sublist = new ArrayList<>();
            for (char ch : input.toCharArray()) {
                sublist.add(ch);
            }
            result.add(sublist);
            return result;
        }

        // Recursive case: Include or exclude the first character of the output string
        char ch = output.charAt(0);
        ArrayList<ArrayList<Character>> include = getSubsequencesAsList(input + ch, output.substring(1));  // Include current character
        ArrayList<ArrayList<Character>> exclude = getSubsequencesAsList(input, output.substring(1));        // Exclude current character

        // Combine the results from both cases
        include.addAll(exclude);
        return include;
    }

    // Function to find all subsequences including ASCII representations of characters
    static void getSubsequencesWithAscii(String input, String output) {
        // Base case: If the output string is empty, print the current subsequence
        if (output.isEmpty()) {
            System.out.println(input);
            return;
        }

        // Recursive case: Include, exclude, or include ASCII value of the current character
        char ch = output.charAt(0);
        getSubsequencesWithAscii(input + ch, output.substring(1));   // Include current character
        getSubsequencesWithAscii(input, output.substring(1));        // Exclude current character
        getSubsequencesWithAscii(input + (ch + 0), output.substring(1));  // Include ASCII value of character
    }

    // Function to find all subsets of an integer array
    static List<List<Integer>> getSubsets(int[] arr) {
        List<List<Integer>> outerList = new ArrayList<>();
        outerList.add(new ArrayList<>());  // Start with the empty subset

        // Iterate through the array and add each element to existing subsets
        for (int num : arr) {
            int size = outerList.size();
            for (int i = 0; i < size; i++) {
                List<Integer> subset = new ArrayList<>(outerList.get(i));
                subset.add(num);
                outerList.add(subset);
            }
        }
        return outerList;
    }

    // Function to find all subsets of an integer array, handling duplicates
    static List<List<Integer>> getSubsetsWithDuplicates(int[] arr) {
        Arrays.sort(arr);  // Sort the array to handle duplicates
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());  // Start with the empty subset
        int start = 0;
        int end = 0;

        // Iterate through the array and avoid duplicating subsets
        for (int i = 0; i < arr.length; i++) {
            start = 0;
            if (i > 0 && arr[i] == arr[i - 1]) {
                start = end + 1;  // Skip duplicates
            }
            end = outer.size() - 1;
            int size = outer.size();
            for (int j = start; j < size; j++) {
                List<Integer> subset = new ArrayList<>(outer.get(j));
                subset.add(arr[i]);
                outer.add(subset);
            }
        }
        return outer;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Example for subsequences of a string (User input)
        System.out.println("Enter a string for subsequences:");
        String inputStr = scanner.nextLine();  // User input for subsequences
        System.out.println("Subsequences of \"" + inputStr + "\": " + getSubsequences("", inputStr));

        // Example for subsequences as lists of characters (User input)
        System.out.println("Subsequences as lists of characters of \"" + inputStr + "\": " + getSubsequencesAsList("", inputStr));

        // Example for subsequences with ASCII representation (User input)
        System.out.println("Subsequences with ASCII of \"" + inputStr + "\": ");
        getSubsequencesWithAscii("", inputStr);

        // Example for subsets of an array (User input)
        System.out.println("Enter array elements (comma-separated for subsets):");
        String arrInput = scanner.nextLine();
        String[] arrStr = arrInput.split(",");
        int[] arr = new int[arrStr.length];
        for (int i = 0; i < arrStr.length; i++) {
            arr[i] = Integer.parseInt(arrStr[i].trim());
        }

        // Example for subsets of an array with duplicates (User input)
        System.out.println("Subsets of the array " + Arrays.toString(arr) + ": " + getSubsets(arr));
        System.out.println("Subsets of the array " + Arrays.toString(arr) + " with duplicates handled: " + getSubsetsWithDuplicates(arr));

        scanner.close();
    }
}
