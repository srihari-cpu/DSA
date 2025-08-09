package recursion;

public class LeetCodeSteps {
    public static void main(String[] args) {
        System.out.println(steps(41));
    }
    public static int steps(int num){
        return helper(num,0);
    }
    public static int helper(int num,int steps){
        if (num == 0) {
            return steps;
        }
        if((num&1)==0){
            return helper(num/2,++steps);
        }
        return helper(num-1,++steps);
    }
}
