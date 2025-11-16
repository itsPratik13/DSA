import java.util.ArrayList;
import java.util.*;

public class Permutations {
    static void permutations(String ip, String op) {
        if (ip.length() == 0) {
            System.out.println(op);
            return;
        }

        for (int i = 0; i < ip.length(); i++) {
            char ch = ip.charAt(i);
            String left = ip.substring(0, i);
            String right = ip.substring(i + 1);
            permutations(left + right, op + ch);
        }
    }
    static ArrayList<String> permutationslist(String ip, String op) {
        if (ip.length() == 0) {
           ArrayList<String> list=new ArrayList<>();
           list.add(op);
           return list;
        }
        ArrayList<String> ans=new ArrayList<>();
        for (int i = 0; i < ip.length(); i++) {
            char ch = ip.charAt(i);
            String left = ip.substring(0, i);
            String right = ip.substring(i + 1);
            ans.addAll(permutationslist(left + right, op + ch));
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(permutationslist("abc", ""));
    }
}
