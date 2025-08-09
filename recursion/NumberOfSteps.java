package recursion;

import java.util.Arrays;

public class NumberOfSteps {
    public static void main(String[] args) {
        int num = 14;
        System.out.println(numberOfSteps(num));//6
    }
    public static int numberOfSteps(int num) {
        if(num == 0){
            return 0;
        }
        int steps = 0;
        while(num > 0){
            if(num % 2 != 0){
                steps++;
                --num;
            }
            else{
                num = num/2;
                steps++;
            }
        }
        return steps;
    }

}
