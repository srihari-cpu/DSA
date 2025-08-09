package exceptionHandling;

public class Demo {
    public static void main(String[] args) {
        try{
//            Main.divide(10,0);
            String name = "srihari";
            if(name.equals("srihari")){
                throw new MyException("name is kunal");
            }
        }catch (MyException myE){
            System.err.println(myE.getMessage());
        }
        catch (Exception e){
            System.out.println("General Exception");
            System.err.println(e.getMessage());
        }finally {
            System.out.println("it is always execute");
        }


    }
}
