package accenture;

public class rat {
    public static void main(String[] args) {
        int rat = 9;
        int units = 2;
        int n = 8;
        int[] houses = {2,8,3,5,7,4,1,2};
        System.out.println(findHouse(rat,units,n,houses));
    }
    public static int findHouse(int r,int u, int n,int[] houses){
        if(n==0){
            return -1;
        }
        int req = r*u;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum += houses[i];
            if(req<=sum){
                return i+1;
            }
        }
        return 0;
    }
}
