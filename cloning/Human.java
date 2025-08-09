package cloning;

public class Human implements Cloneable {
    int age;
    String name;
    int[] arr;
    Human(int age,String name){
        this.age = age;
        this.name = name;
        arr = new int[]{1, 2, 3, 4, 5};
    }
//   clone method works like this.
//    Human(Human other){
//        this.name = other.name;
//        this.age = other.age;
//    }
    @Override
    protected Object clone() throws CloneNotSupportedException {
        //shallow copy default
        //return super.clone();


        //Deep copy
        Human twin = (Human) super.clone();
        twin.arr = new int[twin.arr.length];
        for(int i=0;i<twin.arr.length;i++){
            twin.arr[i]= this.arr[i];
        }
        return twin;
    }
}
