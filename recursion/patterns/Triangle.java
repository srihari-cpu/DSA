package recursion.patterns;

public class Triangle {
    public static void main(String[] args) {

        triangle2(4,0);
    }

    public static void triangle2(int r,int c){
        if(c==0){
            return ;
        }
        if(c < r){
            System.out.print("*");
            triangle2(r,c+1);
        }else{
            System.out.print("*");
            triangle2(r+1,c);
        }
    }

    public static void triangle1(int n){
        if(n==0){
            return;
        }
        for(int i=0;i<n;i++){
            System.out.print("* ");
        }
        System.out.println();
        triangle1(n-1);
    }
}
