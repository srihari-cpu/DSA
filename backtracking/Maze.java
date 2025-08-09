package backtracking;

import java.util.ArrayList;
import java.util.List;

public class Maze {
    public static void main(String[] args) {
//        System.out.println(maze(3,3));
//        path("",3,3);
//        System.out.println(pathRet("",3,3));
//        System.out.println("D --> Diagonal\nV --> verticle DownWards\nH --> Horizontal Right\n" +
//                pathDiagonalRet("",3,3));
        boolean[][] board = {
                {true,true,true},
                {true,false,true},
                {true,true,true}
        };
        pathWithObstacles("",board,0,0);
    }
    static int maze(int row,int col){
        if(row == 1 || col == 1){
            return 1;
        }
        int left = maze(row-1,col);
        int right = maze(row, col-1);
        return left + right;
    }
    static void path(String p,int row,int col){
        if(row == 1 && col == 1){
            System.out.println(p);
            return ;
        }
        if (row > 1){
            path(p+"D",row-1,col);
        }
        if(col > 1){
            path(p+"R",row, col-1);
        }
    }
    static List<String> pathRet(String p,int row,int col){
        if(row == 1 && col == 1){
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        List<String> res = new ArrayList<>();
        if (row > 1){
            res.addAll(pathRet(p+"D",row-1,col));
        }
        if(col > 1){
            res.addAll(pathRet(p+"R",row, col-1));
        }
        return res;
    }
    static List<String> pathDiagonalRet(String p,int row,int col){
        if(row == 1 && col == 1){
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        List<String> res = new ArrayList<>();
        if(row > 1 && col > 1){
            res.addAll(pathDiagonalRet(p+"D",row-1,col-1));
        }
        if (row > 1){
            res.addAll(pathDiagonalRet(p+"V",row-1,col));
        }
        if(col > 1){
            res.addAll(pathDiagonalRet(p+"H",row, col-1));
        }
        return res;
    }

    public static void pathWithObstacles(String p,boolean[][] maze,int r,int c){
        if(r == maze.length-1 && c == maze[0].length-1){
            System.out.println(p);
            return ;
        }
        if(!maze[r][c]){
            return;
        }
        if(r < maze.length-1){
            pathWithObstacles(p+"D",maze,r+1,c);
        }
        if(c < maze[0].length-1){
            pathWithObstacles(p+"R",maze,r,c+1);
        }
    }
}
