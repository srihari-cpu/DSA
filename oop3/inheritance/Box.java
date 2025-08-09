package oop3.inheritance;

public class Box {
    int l;
    int weight;
    int h;
    Box(){

    }
    Box(int l, int w){
//        super(); //Object class
        this.l=l;
        this.weight=w;
    }
    Box(int l, int w, int h){
        this.l=l;
        this.weight=w;
        this.h=h;
    }
    public void display(){
        System.out.println(l + "\n" + weight + "\n" + h);
    }
}
class BoxWeight extends Box{
    int weight;
    BoxWeight(){

    }
    BoxWeight(int l,int w,int h,int weight){
        super(l,w,h);
        this.weight=weight;
        //with this key word we can access the variables also
        //but if child class and parent class hava same variable then we use super key word
        //to access the parent class variable
//        System.out.println(super.weight);//calls parent class variable
//        System.out.println(this.weight);//calls child class variable
    }
}
