package accenture;

public class TeamFormation {
    public static void main(String[] args) {
        int n = 6;
        int m = 4;
        System.out.println(maxTeam(n,m));
    }
    public  static  int maxTeam(int n,int m){
        int min = n<m?n:m;
        int team = (n+m)/4;
        if(team>min){
            return min;
        }
        return team;
    }
}
