import java.util.*;


public class main {
    public static void main(String[] args) {
        DoublyLinkedListcustom list = new DoublyLinkedListcustom();
        list.insertfirstdl(10);  // 10
        list.insertdl(10, 6);     // 10 -> 6
        list.insertdl(6, 10);     // 10 -> 6 -> 10
        list.insertdl(10, 4);     // 10 -> 6 -> 10 -> 4
        list.insertlastdl(10);    // 10 -> 6 -> 10 -> 4 -> 10

        list.displaydl();

        // list.deletekeydl(10); // Deleting the first occurrence of 10
        // list.displaydl();     // Should print list without the first occurrence of 10
        // List<List<Integer>> ans = list.findPairsWithGivenSum(10);
        // System.out.println(ans);
        list.deleteduplicates();
        list.displaydl();
        
    }
}












