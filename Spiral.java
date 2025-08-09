package Array.TwoDArray;

public class Spiral {
  public static void main(String[] args) {
    int[][] arr = new int[4][4];
    int c = 1;
    for (int i = 0; i < 4; i++) {
      for (int j = 0; j < 4; j++) {
        arr[i][j] = c++;
      }
    }
    for (int i = 0; i < 4; i++) {
      for (int j = 0; j < 4; j++) {
        System.out.print(arr[i][j] + "  ");
      }
      System.out.println();
    }

    int startrow = 0;
    int startcol = 0;
    int endrow = arr.length - 1;
    int endcol = arr[0].length - 1;

    System.out.print("the spiral is : ");

    while (startcol <= endcol && startrow <= endrow) {
      // for first row
      for (int top = startrow; top <= endrow; top++) {
        System.out.print(arr[startrow][top] + "  ");
      }

      // last column
      for (int right = startrow + 1; right <= endrow; right++) {
        System.out.print(arr[right][endcol] + "  ");
      }

      // last row
      for (int bottom = endcol - 1; bottom >= startrow; bottom--) {
        System.out.print(arr[endrow][bottom] + "  ");
      }

      // first column
      for (int left = endrow - 1; left >= startrow + 1; left--) {
        System.out.print(arr[left][startcol] + "  ");
      }
      startrow++;
      startcol++;
      endrow--;
      endcol--;
    }
  }
}
