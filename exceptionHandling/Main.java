package exceptionHandling;

public class Main {


    public static void main(String[] args) {
        int a = 9;
        int b = 0;
        try{
            divide(a,b);
        }catch (ArithmeticException e){
            System.out.println("Arithmetic Exception");
            System.err.println(e.getMessage());
        }
        catch (Exception e){
            System.out.println("General Exception");
            System.err.println(e.getMessage());
        }
    }
    public static int divide(int a , int b)throws ArithmeticException{
        if(b==0){
            throw new ArithmeticException("Divide by Zero is Not Possible");
        }
        return a + b;
    }
}
