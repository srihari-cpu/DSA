package interfaces.extendsDemo2.extendsDemo;

public interface A {
   default void fun(){
       System.out.println("this is default A");
   }
}
