package accenture;
import java.util.Scanner;
//the number which is divisible by 1,2,4 and 8 not on 10
public class MetaNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(countMetaNumbers(num));
    }
    public static int countMetaNumbers(int n){
        int count = 0;
        for(int i=0;i<n;i++){
            //if the number is divisible by then it automatically / 2,1
            if(i%4 ==0 && i%8 ==0 && i%10 != 0 ){
                count += 1;
            }
        }
        return count;
    }
}
