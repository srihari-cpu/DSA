package Naveen;

public class Program {
    public static void main(String[] args) {
        int array[]={1,2,0,4,3,0,5,0};
        for(int i=0;i<array.length;i++){
            if(array[i]==0){
                int temp=array[i];
                array[i]=array[i+1];
                array[i+1]=temp;
            }
        }
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array.length;j++){
                System.out.print(array[i]);
            }
            System.out.println();

        }

    }

}

