import java.util.*;

public class Trie {
    static class Node {
        Node[] children;
        boolean eow;

        public Node() {
            children = new Node[26];
            eow = false;
        }
    }

    static Node root = new Node();

    public static void insert(String word) {
        Node current = root;
        int n = word.length();
        for (int i = 0; i < n; i++) {
            int index = word.charAt(i) - 'a';
            if (current.children[index] == null) {
                current.children[index] = new Node(); // creates new node but doesnt push value;
            }
            current = current.children[index];
        }
        current.eow = true;
    }

    public static boolean search(String key) {
        Node current = root;
        int n = key.length();
        for (int i = 0; i < n; i++) {
            int index = key.charAt(i) - 'a';
            if (current.children[index] == null) {
                return false;
            }
            current = current.children[index];

        }
        return current.eow;
    }

    public boolean wordbreak(String s) {
        if (s.length() == 0) {
            return true;
        }
        for (int i = 1; i <= s.length(); i++) {
            String firstpart = s.substring(0, i);
            String lastpart = s.substring(i);
            if (search(firstpart) && wordbreak(lastpart)) {
                return true;
            }

        }
        return false;

    }

    public boolean startswith(String s) {
        Node current = root;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            int index = s.charAt(i) - 'a';
            if (current.children[index] == null) {
                return false;
            }
            current = current.children[index];

        }
        return true;

    }
    public int uniquesubstring(String s){
        int n=s.length();
        for(int i=0;i<n;i++){
            String suffix=s.substring(i);
            insert(suffix);
        }
        return CountNodes(root);
    }
    public int CountNodes(Node root){
        if(root==null){
            return 0;
        }
        int count=0;
        for(int i=0;i<26;i++){
            if(root.children[i]!=null){
                count=count+CountNodes(root.children[i]);
            }
        }
        return count+1;

    }

    public static void main(String[] args) {
        Trie trie = new Trie();
       /*  String words[] = { "i", "like", "sam", "samsung", "mobile" };
        for (String word : words) {
            insert(word);
        }*/
         // System.out.println(trie.startswith("mob"));
        String str="aaaa";
        System.out.println(trie.uniquesubstring(str));
       
    }
}
