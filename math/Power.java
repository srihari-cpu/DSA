package math;

public class Power {
    public static void main(String[] args) {
        int base = 2;
        int power = 0;
        System.out.println(power(base,power));

    }
    public static int power(int base,int power){
        if(power == 0){
            return 1;
        }
        int ans = 1;
        while(power!=0){

            if((power&1)==1){
                ans = ans * base;
            }
            base = base * base;
            power = power>>1;
        }
        return ans;
    }
}
