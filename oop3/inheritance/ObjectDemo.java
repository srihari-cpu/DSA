package oop3.inheritance;

public class ObjectDemo {
    int num;
    public ObjectDemo(int num) {
        super();
        this.num=num;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public int hashCode() {
        return num;
    }
    @Override
    public boolean equals(Object obj) {
        return this.num == ((ObjectDemo)obj).num;
    }
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static void main(String[] args) {
        ObjectDemo obj1 = new ObjectDemo(32);
        ObjectDemo obj2 = new ObjectDemo(32);
//        System.out.println(obj1.hashCode());
//        System.out.println(obj2.hashCode());
        //check pointing to the same obj or not
//        if(obj1 == obj2){
//            System.out.println("Obj1 == obj2");
//        }
        //check by values
//        if(obj1.equals(obj2)){
//            System.out.println("obj1.equals(obj2)");
//        }
        System.out.println(obj1 instanceof  ObjectDemo);
        System.out.println(obj1.getClass().getName());
    }
}
