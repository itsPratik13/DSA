import java.util.ArrayList;

public class Maze {
    static int count(int row,int col){
        if(row==1||col==1){
            return 1;

        }
        int left=count(row -1, col);
        int right=count(row, col-1);
        return left+right;

    }
    static void path(String p, int row,int col){
        if(row==1 && col==1){
            System.out.println(p);
            return;
        }
        if(row>1){
            path(p+'V', row-1, col);
        }
        if(col>1){
            path(p+'H', row, col-1);
        }
    }
    static ArrayList<String> pathall(String p,int row,int col){
        if(row==1 && col==1){
            ArrayList<String> list=new ArrayList<>();
          list.add(p);
          return list;
            
        }
        ArrayList<String> list=new ArrayList<>();
        if(row>1){
          list.addAll(pathall(p+'V', row-1, col));
        }
        if(col>1){
            list.addAll(pathall(p+'H', row, col-1));
        }
        if(row>1 && col>1){
            list.addAll(pathall(p+'D', row-1, col-1));
        }
        return list;
    }
    static void pathrestrictions(String p, boolean[][] maze, int r, int c) {
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(p);
            return;
        }
        if (!maze[r][c]) {
            return;
        }
        if (r < maze.length - 1) {
            pathrestrictions(p + 'D', maze, r+1, c);
        }
        if (c < maze[0].length - 1) {
            pathrestrictions(p + 'R', maze, r, c+1);
        }
    }
    static void allpaths(String p, boolean[][] maze, int r, int c) {
        if (r == maze.length - 1 && c == maze[0].length - 1) {
            System.out.println(p);
            return;
        }
        if (!maze[r][c]) {
            return;
        }
        // i am considering this block in my path
        maze[r][c] = false;
        if (r < maze.length - 1) {
            allpaths(p + 'D', maze, r+1, c);
        }
        if (c < maze[0].length - 1) {
            allpaths(p + 'R', maze, r, c+1);
        }
        if (r > 0) {
            allpaths(p + 'U', maze, r-1, c);
        }
        if (c > 0) {
            allpaths(p + 'L', maze, r, c-1);
        }
        // this line is where the function will be over
        // so before the function gets removed, also remove the changes that were made by that function
        maze[r][c] = true;
    }
   public static void main(String[] args) {
        //System.out.println(count(3, 3));
        boolean[][] board = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
    };
    int[][] path = new int[board.length][board[0].length];
    allpaths("", board, 0, 0);
     
    }
}
