package math;

import java.util.Arrays;

public class FlipAnImage {
    public static void main(String[] args) {
        int[][] image = {{1,1,0},{1,0,1},{0,0,0}};
        flipAndInvertImage(image);
        for(int[] row:image){
            for(int i=0;i<row.length;i++){
                System.out.print(row[i] + " ");
            }
            System.out.println();
        }
    }
    public static int[][] flipAndInvertImage(int[][] image) {
        for (int[] row : image){
            //reverse the row
            //xor it
            for(int i=0;i<(image[0].length+1)/2;i++){
                int temp = row[i];
                row[i] = row[row.length-1-i]^1;
                row[row.length-1-i]=temp^1;
            }
        }
        return  image;
    }

}
