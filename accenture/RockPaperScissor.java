package accenture;
import java.util.Scanner;
public class RockPaperScissor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice = sc.next();
        System.out.println(playGame(choice));
    }
    public static String playGame(String choice){
        String ans = "";
        if(choice.toLowerCase().equals("scissors")){
            ans = "rock";
        }else if(choice.toLowerCase().equals("paper")){
            ans = "scissor";
        }else{
            ans = "paper";
        }
        return ans;
    }
}
