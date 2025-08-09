package arrayList;

public class WaterContainer {
    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
//        int[] height={1,1};

        System.out.println(maxArea(height));

    }

    public static int maxArea(int[] height) {
        int len=height.length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<len;i++){
            for (int j=i+1;j<len;j++){
                int width=j-i;
                int h=Math.min(height[i],height[j]);
                int area=h*width;
                max=Math.max(area,max);


            }

        }
        return max;

    }
}
