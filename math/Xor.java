package math;

public class Xor {
    public static void main(String[] args) {
        int n =20;
        for(int i=0;i<=n;i++){
            if(i%4==0){
                System.out.println(i);
            } else if (i%4==1) {
                System.out.println(1);
            }else if (i%4==2) {
                System.out.println(i+1);
            }else if (i%4==3) {
                System.out.println(0);
            }
        }
        //0, 1, 3, 0, 4, 1, 7, 0, 8, 1, 11, 0, 12, 1, 15, 0, 16, 1, 19, 0, 20
    }
}
