import java.util.*;

public class Backtracking {

    /* make max string using k swaps */
    String result = "";

    public String maxbykswaps(String s, int k) {
        result = s;

        swappingdigits(s.toCharArray(), k, 0);
        return result;

    }

    public void swappingdigits(char[] s, int k, int start) {
        if (k == 0 || start == s.length) {
            return;
        }
        char maxchar = s[start];
        /* finding the maximum character to swap */
        for (int i = start + 1; i < s.length; i++) {
            if (s[i] > maxchar) {
                maxchar = s[i];
            }
        }
        if (maxchar != s[start]) {
            k--;
        }
        /* now swap when found better char */
        for (int i = start + 1; i < s.length; i++) {
            if (s[i] == maxchar && s[start] < s[i]) {
                swap(s, start, i);
                String curr = new String(s);
                if (curr.compareTo(result) > 0) {
                    result = curr;
                }

                swappingdigits(s, k, start + 1);

                swap(s, start, i);

            }
            if (maxchar == s[start]) {
                swappingdigits(s, k, start + 1);
            }
        }

    }

    /* swap function */
    public void swap(char[] s, int start, int i) {
        char temp = s[start];
        s[start] = s[i];
        s[i] = temp;
    }

    /* */

    /* N Digit numbers with digits in increasing order */
    public List<Integer> increasingNumbers(int n) {
        List<Integer> list = new ArrayList<>();
        if (n == 1) {
            for (int i = 0; i < 10; i++) {
                list.add(i);
            }
            return list;

        }
        List<Integer> temp = new ArrayList<>();
        solve(list, temp, n);
        return list;
    }

    public void solve(List<Integer> list, List<Integer> temp, int n) {
        if (n == 0) {
            int ans = 0;
            for (int digit : temp) {
                ans = (ans * 10) + digit;
            }
            list.add(ans);
            return;
        }

        for (int i = 0; i <= 9; i++) {
            if (temp.isEmpty() || i > temp.get(temp.size() - 1)) {
                temp.add(i);
                solve(list, temp, n - 1);
                temp.remove(temp.size() - 1);
            }
        }

    }

    /* */
    /* Rat in a maze problem */

    /* */

    /* Kunal backtracking */
    /* Counting paths */
    static int CountPaths(int r, int c) {
        if (r == 1 || c == 1) {
            return 1;
        }
        int rowdecr = CountPaths(r - 1, c);
        int coldecr = CountPaths(r, c - 1);
        int diagonal = CountPaths(r - 1, c - 1);

        return rowdecr + coldecr + diagonal;

    }

    static ArrayList<String> PathwithDirections(String ans, int r, int c) {
        if (r == 1 && c == 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(ans);
            return list;

        }
        ArrayList<String> list = new ArrayList<>();
        if (r > 1) {
            list.addAll(PathwithDirections(ans + "D", r - 1, c)); // move down
        }
        if (c > 1) {
            list.addAll(PathwithDirections(ans + "R", r, c - 1)); // move right
        }

        return list;

    }

    static ArrayList<String> PathwithDiagonal(String ans, int r, int c) {
        if (r == 1 && c == 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(ans);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        if (r > 1) {
            list.addAll(PathwithDiagonal(ans + "V", r - 1, c)); // move down
        }
        if (c > 1) {
            list.addAll(PathwithDiagonal(ans + "H", r, c - 1)); // move right
        }
        if (r > 1 && c > 1) {
            list.addAll(PathwithDiagonal(ans + "D", r - 1, c - 1)); // move diagonal

        }
        return list;
    }

    static ArrayList<String> PathwithObstacles(String ans, boolean[][] maze, int r, int c) {
        if (r >= maze.length || c >= maze[0].length || !maze[r][c]) { // out of bounds or blocked
            return new ArrayList<>();

        }
        if (r == maze.length - 1 && c == maze[0].length - 1) { // reached the destination
            ArrayList<String> list = new ArrayList<>();
            list.add(ans);
            return list;
        }

        ArrayList<String> list = new ArrayList<>();

        list.addAll(PathwithObstacles(ans + "D", maze, r + 1, c)); // move down

        list.addAll(PathwithObstacles(ans + "R", maze, r, c + 1)); // move right

        return list;
    }

    static void AllPaths(String ans, boolean[][] maze, int r, int c) {
        if (r >= maze.length || c >= maze[0].length || !maze[r][c]) { // o

            return;
        }
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(ans);
            return;

        }
        maze[r][c] = false;

        // Explore in all 4 directions
        if (r < maze.length - 1) { // Move Down
            AllPaths(ans + 'D', maze, r + 1, c);
        }
        if (c < maze[0].length - 1) { // Move Right
            AllPaths(ans + 'R', maze, r, c + 1);
        }
        if (r > 0) { // Move Up
            AllPaths(ans + 'U', maze, r - 1, c);
        }
        if (c > 0) { // Move Left
            AllPaths(ans + 'L', maze, r, c - 1);
        }

        // Backtrack: unmark the cell as visited
        maze[r][c] = true;

    }
    /* */

    public static void main(String[] args) {
        Backtracking bt = new Backtracking();
        // System.out.println(bt.maxbykswaps("4577", 2));
        // System.out.println("Increasing Numbers (n=2): " + bt.increasingNumbers(2));
        // System.out.println(bt.PathwithDiagonal("", 3, 3));
        // System.out.println(bt.CountPaths(3, 3));
        boolean[][] board = {

                { true, true, true }, { true, true, true }, { true, true, true }
        };
        // System.out.println(bt.PathwithObstacles("", board, 0, 0));
        bt.AllPaths("", board, 0, 0);

    }
}
